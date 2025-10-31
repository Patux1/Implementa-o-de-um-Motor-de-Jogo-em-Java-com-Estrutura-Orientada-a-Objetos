/**
 * Classe GameEngine - Aplicação de teste do motor de jogo
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class GameEngine {
    
    public static void main(String[] args) {
        System.out.println("=== MOTOR DE JOGO - TESTE COMPLETO ===\n");
        
        // Log das operações
        System.out.println("LOG DE OPERAÇÕES:");
        System.out.println("1. Criando jogo padrão...");
        
        // A1: Criação do jogo padrão
        Game game = new Game();
        
        System.out.println("2. Exibindo jogo padrão:");
        game.display();
        
        // A2: Testando operações de cena
        System.out.println("\n3. Testando operações de cena...");
        Scene testScene = new Scene("Test Scene");
        game.addScene(testScene);
        
        System.out.println("4. Adicionando nova cena 'Test Scene'");
        System.out.println("5. Cenas no jogo: " + game.getScenes().size());
        
        // A3: Testando operações de objeto de jogo
        System.out.println("\n6. Testando operações de objeto de jogo...");
        
        // Obtendo a cena principal
        Scene mainScene = game.getScene("Main Scene");
        if (mainScene != null) {
            // Criando novo objeto de jogo
            GameObject newObject = new GameObject("Novo Objeto");
            mainScene.addGameObject(newObject);
            
            // Adicionando componentes
            System.out.println("7. Adicionando componentes ao novo objeto...");
            newObject.addComponent(new Mesh(newObject, "Nova Malha", "Novo Material"));
            newObject.addComponent(new Light(newObject, Light.LightType.DIRECIONAL, 255, 0, 0));
            
            // Criando objeto filho
            GameObject childObject = new GameObject("Objeto Filho");
            newObject.addChild(childObject);
            childObject.addComponent(new Camera(childObject, Camera.ProjectionType.PARALELA, 45.0, 0.5, 50.0));
            
            System.out.println("8. Criado objeto filho com componente Camera");
        }
        
        // A4: Testando inspeção de componentes
        System.out.println("\n9. Testando inspeção de componentes...");
        System.out.println("10. Inspecionando componentes do objeto Cube:");
        
        if (mainScene != null) {
            GameObject cube = mainScene.getGameObject("Cube");
            if (cube != null) {
                cube.traverseComponents(Component::inspect);
            }
        }
        
        // Testando modificação de atributos dos componentes
        System.out.println("\n11. Modificando atributos de componentes...");
        if (mainScene != null) {
            GameObject light = mainScene.getGameObject("Light");
            if (light != null) {
                Light lightComponent = (Light) light.getComponent("Light");
                if (lightComponent != null) {
                    lightComponent.setType(Light.LightType.DIRECIONAL);
                    lightComponent.setColor(255, 100, 50);
                    System.out.println("12. Modificado tipo e cor da luz");
                }
            }
            
            GameObject camera = mainScene.getGameObject("Main Camera");
            if (camera != null) {
                Camera cameraComponent = (Camera) camera.getComponent("Camera");
                if (cameraComponent != null) {
                    cameraComponent.setProjectionType(Camera.ProjectionType.PARALELA);
                    cameraComponent.setViewAngle(75.0);
                    System.out.println("13. Modificado tipo de projeção e ângulo da câmera");
                }
                
                Transform transform = (Transform) camera.getComponent("Transform");
                if (transform != null) {
                    transform.setPosition(new Vector3D(10, 5, -3));
                    transform.setRotation(new Vector3D(15, 30, 0));
                    transform.setScale(1.5);
                    System.out.println("14. Modificado transform da câmera");
                }
            }
        }
        
        // A5: Testando operações de arquivo
        System.out.println("\n15. Testando salvamento em arquivo...");
        boolean saved = game.saveSceneToFile("Main Scene", "main_scene.txt");
        if (saved) {
            System.out.println("16. Cena 'Main Scene' salva em 'main_scene.txt'");
        } else {
            System.out.println("16. Erro ao salvar cena");
        }
        
        // Removendo todas as cenas e carregando do arquivo
        System.out.println("\n17. Removendo todas as cenas do jogo...");
        game.removeAllScenes();
        System.out.println("18. Cenas no jogo após remoção: " + game.getScenes().size());
        
        System.out.println("\n19. Carregando cena do arquivo...");
        boolean loaded = game.loadSceneFromFile("main_scene.txt");
        if (loaded) {
            System.out.println("20. Cena carregada com sucesso");
        } else {
            System.out.println("20. Erro ao carregar cena");
        }
        
        // Testando remoção de componentes e objetos
        System.out.println("\n21. Testando remoções...");
        if (mainScene != null) {
            GameObject newObj = mainScene.getGameObject("Novo Objeto");
            if (newObj != null) {
                // Tentando remover Transform (deve falhar)
                boolean removed = newObj.removeComponent("Transform");
                System.out.println("22. Tentativa de remover Transform: " + (removed ? "Sucesso" : "Falhou (esperado)"));
                
                // Removendo componente Mesh
                removed = newObj.removeComponent("Mesh");
                System.out.println("23. Remoção de componente Mesh: " + (removed ? "Sucesso" : "Falhou"));
                
                // Removendo objeto filho
                removed = newObj.removeChild("Objeto Filho");
                System.out.println("24. Remoção de objeto filho: " + (removed ? "Sucesso" : "Falhou"));
            }
        }
        
        // Exibição final do jogo
        System.out.println("\n25. ESTADO FINAL DO JOGO:");
        System.out.println("==========================");
        game.display();
        
        // Demonstrando atravessamento
        System.out.println("\n26. DEMONSTRAÇÃO DE ATRAVESSAMENTO:");
        System.out.println("Listando todas as cenas:");
        game.traverseScenes(scene -> System.out.println("- " + scene.getName()));
        
        if (mainScene != null) {
            System.out.println("\nListando objetos na Main Scene:");
            mainScene.traverseGameObjects(obj -> System.out.println("- " + obj.getName()));
        }
        
        // Teste extra: adicionar/remover objetos filhos e componentes
        if (mainScene != null) {
            System.out.println("\n27. Teste extra: Adicionando hierarquia de objetos e componentes...");
            GameObject parent = new GameObject("Pai");
            GameObject filho1 = new GameObject("Filho1");
            GameObject filho2 = new GameObject("Filho2");
            mainScene.addGameObject(parent);
            parent.addChild(filho1);
            parent.addChild(filho2);
            filho1.addComponent(new Mesh(filho1, "MeshFilho1", "Mat1"));
            filho2.addComponent(new Light(filho2, Light.LightType.PONTUAL, 100, 200, 50));
            System.out.println("28. Estrutura de objetos após adição:");
            parent.display();

            System.out.println("\n29. Removendo componente Mesh de Filho1 e removendo Filho2...");
            filho1.removeComponent("Mesh");
            parent.removeChild("Filho2");
            parent.display();
        }

        // Teste extra: exibir estrutura após carregar do arquivo
        System.out.println("\n30. Exibindo estrutura da cena carregada do arquivo:");
        Scene loadedScene = game.getScene("Main Scene");
        if (loadedScene != null) {
            loadedScene.display();
        }
        
        System.out.println("\n=== FIM DO TESTE ===");
    }
} 