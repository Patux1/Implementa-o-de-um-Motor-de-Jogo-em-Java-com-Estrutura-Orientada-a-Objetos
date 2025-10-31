/**
 * Classe abstrata Component - Base para todos os componentes
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public abstract class Component {
    protected GameObject gameObject;
    
    public Component(GameObject gameObject) {
        this.gameObject = gameObject;
    }
    
    public GameObject getGameObject() {
        return gameObject;
    }
    
    public String getClassName() {
        return this.getClass().getSimpleName();
    }
    
    public abstract void inspect();
} 