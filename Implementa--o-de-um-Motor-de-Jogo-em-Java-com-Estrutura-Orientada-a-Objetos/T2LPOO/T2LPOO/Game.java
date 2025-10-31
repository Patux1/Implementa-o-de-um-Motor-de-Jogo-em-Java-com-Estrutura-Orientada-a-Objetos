import java.util.*;
import java.util.function.Consumer;
import java.io.*;

/**
 * Classe Game - Representa um jogo com lista de cenas
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class Game {
    private List<Scene> scenes;
    
    public Game() {
        this.scenes = new ArrayList<>();
        
        // Criar a cena padrão "Main Scene"
        Scene mainScene = new Scene("Main Scene");
        scenes.add(mainScene);
    }
    
    public List<Scene> getScenes() { 
        return new ArrayList<>(scenes); 
    }
    
    // Operações com cenas
    public void addScene(Scene scene) {
        if (scene != null && !scenes.contains(scene)) {
            scenes.add(scene);
        }
    }
    
    public boolean removeScene(String sceneName) {
        for (Scene scene : scenes) {
            if (scene.getName().equals(sceneName)) {
                scenes.remove(scene);
                return true;
            }
        }
        return false;
    }
    
    public void removeAllScenes() {
        scenes.clear();
    }
    
    public Scene getScene(String sceneName) {
        for (Scene scene : scenes) {
            if (scene.getName().equals(sceneName)) {
                return scene;
            }
        }
        return null;
    }
    
    public void traverseScenes(Consumer<Scene> action) {
        for (Scene scene : scenes) {
            action.accept(scene);
        }
    }
    
    // Operações de arquivo
    public boolean saveSceneToFile(String sceneName, String filename) {
        Scene scene = getScene(sceneName);
        if (scene == null) {
            return false;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("SCENE:" + scene.getName());
            
            for (GameObject gameObject : scene.getRootObjects()) {
                saveGameObjectToFile(gameObject, writer, 0);
            }
            
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao salvar cena: " + e.getMessage());
            return false;
        }
    }
    
    private void saveGameObjectToFile(GameObject gameObject, PrintWriter writer, int level) {
        String indent = "  ".repeat(level);
        writer.println(indent + "GAMEOBJECT:" + gameObject.getName());
        
        // Salvar componentes
        for (Component component : gameObject.getComponents()) {
            writer.println(indent + "  COMPONENT:" + component.getClassName());
        }
        
        // Salvar filhos recursivamente
        for (GameObject child : gameObject.getChildren()) {
            saveGameObjectToFile(child, writer, level + 1);
        }
    }
    
    public boolean loadSceneFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            Scene scene = null;
            Stack<GameObject> objectStack = new Stack<>();
            int lastIndent = 0;

            while ((line = reader.readLine()) != null) {
                int indent = 0;
                while (indent < line.length() && line.charAt(indent) == ' ') indent++;
                String trimmed = line.trim();

                if (trimmed.startsWith("SCENE:")) {
                    String sceneName = trimmed.substring(6);
                    scene = new Scene(sceneName);
                    scene.removeAllGameObjects();
                    scenes.add(scene);
                    objectStack.clear();
                    lastIndent = 0;
                } else if (trimmed.startsWith("GAMEOBJECT:") && scene != null) {
                    String gameObjectName = trimmed.substring(11);
                    GameObject gameObject = new GameObject(gameObjectName);
                    // Se for raiz
                    if (indent == 0) {
                        scene.addGameObject(gameObject);
                        objectStack.clear();
                        objectStack.push(gameObject);
                    } else {
                        // Se for filho, encontrar o pai correto na pilha
                        while (objectStack.size() > 0 && indent <= lastIndent) {
                            objectStack.pop();
                            lastIndent--;
                        }
                        if (!objectStack.isEmpty()) {
                            objectStack.peek().addChild(gameObject);
                        }
                        objectStack.push(gameObject);
                    }
                    lastIndent = indent;
                } else if (trimmed.startsWith("COMPONENT:") && !objectStack.isEmpty()) {
                    String compType = trimmed.substring(10);
                    GameObject current = objectStack.peek();
                    if (compType.equals("Mesh")) {
                        current.addComponent(new Mesh(current));
                    } else if (compType.equals("Light")) {
                        current.addComponent(new Light(current));
                    } else if (compType.equals("Camera")) {
                        current.addComponent(new Camera(current));
                    } // Transform já é adicionado por padrão
                }
            }
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao carregar cena: " + e.getMessage());
            return false;
        }
    }
    
    // Exibição do jogo
    public void display() {
        System.out.println("=== JOGO ===");
        System.out.println("Número de cenas: " + scenes.size());
        System.out.println();
        
        for (Scene scene : scenes) {
            scene.display();
            System.out.println("====================");
        }
    }
} 