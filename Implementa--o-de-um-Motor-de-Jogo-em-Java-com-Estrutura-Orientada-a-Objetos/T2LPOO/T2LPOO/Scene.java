import java.util.*;
import java.util.function.Consumer;

/**
 * Classe Scene - Representa uma cena do jogo
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class Scene {
    private String name;
    private List<GameObject> rootObjects;
    
    public Scene(String name) {
        this.name = name;
        this.rootObjects = new ArrayList<>();
        
        // Criar os três objetos padrão: Cube, Light, Main Camera
        createDefaultObjects();
    }
    
    private void createDefaultObjects() {
        // Objeto Cube com componente Mesh
        GameObject cube = new GameObject("Cube");
        cube.setScene(this);
        cube.addComponent(new Mesh(cube, "Cube Mesh", "Default Material"));
        rootObjects.add(cube);
        
        // Objeto Light com componente Light
        GameObject light = new GameObject("Light");
        light.setScene(this);
        light.addComponent(new Light(light));
        rootObjects.add(light);
        
        // Objeto Main Camera com componente Camera
        GameObject mainCamera = new GameObject("Main Camera");
        mainCamera.setScene(this);
        mainCamera.addComponent(new Camera(mainCamera));
        rootObjects.add(mainCamera);
    }
    
    // Getters e Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<GameObject> getRootObjects() { return new ArrayList<>(rootObjects); }
    
    // Operações com objetos de jogo
    public void addGameObject(GameObject gameObject) {
        if (gameObject != null && !rootObjects.contains(gameObject)) {
            rootObjects.add(gameObject);
            gameObject.setScene(this);
            gameObject.setParent(null); // Objetos da raiz não têm pai
        }
    }
    
    public boolean removeGameObject(String gameObjectName) {
        for (GameObject gameObject : rootObjects) {
            if (gameObject.getName().equals(gameObjectName)) {
                rootObjects.remove(gameObject);
                gameObject.setScene(null);
                return true;
            }
        }
        return false;
    }
    
    public void removeAllGameObjects() {
        for (GameObject gameObject : rootObjects) {
            gameObject.setScene(null);
        }
        rootObjects.clear();
    }
    
    public GameObject getGameObject(String gameObjectName) {
        for (GameObject gameObject : rootObjects) {
            if (gameObject.getName().equals(gameObjectName)) {
                return gameObject;
            }
        }
        return null;
    }
    
    public void traverseGameObjects(Consumer<GameObject> action) {
        for (GameObject gameObject : rootObjects) {
            action.accept(gameObject);
        }
    }
    
    // Exibição da cena
    public void display() {
        System.out.println("Cena: " + name);
        System.out.println("Objetos na raiz:");
        for (GameObject gameObject : rootObjects) {
            gameObject.display();
            System.out.println("---");
        }
    }
} 