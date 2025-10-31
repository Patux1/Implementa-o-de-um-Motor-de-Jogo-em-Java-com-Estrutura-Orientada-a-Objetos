import java.util.*;
import java.util.function.Consumer;

/**
 * Classe GameObject - Representa um objeto de jogo
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class GameObject {
    private String name;
    private GameObject parent;
    private Scene scene;
    private List<GameObject> children;
    private List<Component> components;
    
    public GameObject(String name) {
        this.name = name;
        this.parent = null;
        this.scene = null;
        this.children = new ArrayList<>();
        this.components = new ArrayList<>();
        
        // Todo objeto de jogo deve ter um componente Transform
        this.components.add(new Transform(this));
    }
    
    // Getters e Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public GameObject getParent() { return parent; }
    public void setParent(GameObject parent) { this.parent = parent; }
    
    public Scene getScene() { return scene; }
    public void setScene(Scene scene) { this.scene = scene; }
    
    public List<GameObject> getChildren() { return new ArrayList<>(children); }
    public List<Component> getComponents() { return new ArrayList<>(components); }
    
    // Operações com filhos
    public void addChild(GameObject child) {
        if (child != null && !children.contains(child)) {
            children.add(child);
            child.setParent(this);
            child.setScene(this.scene);
        }
    }
    
    public boolean removeChild(String childName) {
        for (GameObject child : children) {
            if (child.getName().equals(childName)) {
                children.remove(child);
                child.setParent(null);
                child.setScene(null);
                return true;
            }
        }
        return false;
    }
    
    public void removeAllChildren() {
        for (GameObject child : children) {
            child.setParent(null);
            child.setScene(null);
        }
        children.clear();
    }
    
    public GameObject getChild(String childName) {
        for (GameObject child : children) {
            if (child.getName().equals(childName)) {
                return child;
            }
        }
        return null;
    }
    
    public void traverseChildren(Consumer<GameObject> action) {
        for (GameObject child : children) {
            action.accept(child);
        }
    }
    
    // Operações com componentes
    public boolean addComponent(Component component) {
        if (component == null) return false;
        
        // Verificar se já existe um componente do mesmo tipo
        for (Component c : components) {
            if (c.getClass().equals(component.getClass())) {
                return false; // Não pode ter componentes duplicados do mesmo tipo
            }
        }
        
        components.add(component);
        return true;
    }
    
    public boolean removeComponent(String componentClassName) {
        // Não pode remover Transform
        if (componentClassName.equals("Transform")) {
            return false;
        }
        
        for (Component component : components) {
            if (component.getClassName().equals(componentClassName)) {
                components.remove(component);
                return true;
            }
        }
        return false;
    }
    
    public void removeAllComponents() {
        // Remove todos exceto Transform
        components.removeIf(component -> !component.getClassName().equals("Transform"));
    }
    
    public Component getComponent(String componentClassName) {
        for (Component component : components) {
            if (component.getClassName().equals(componentClassName)) {
                return component;
            }
        }
        return null;
    }
    
    public void traverseComponents(Consumer<Component> action) {
        for (Component component : components) {
            action.accept(component);
        }
    }
    
    // Exibição do objeto de jogo
    public void display() {
        System.out.println("Objeto de Jogo: " + name);
        if (parent != null) {
            System.out.println("Pai: " + parent.getName());
        } else {
            System.out.println("Pai: (raiz)");
        }
        
        System.out.println("Componentes:");
        for (Component component : components) {
            component.inspect();
            System.out.println();
        }
        
        if (!children.isEmpty()) {
            System.out.println("Filhos:");
            for (GameObject child : children) {
                child.display();
            }
        }
    }
} 