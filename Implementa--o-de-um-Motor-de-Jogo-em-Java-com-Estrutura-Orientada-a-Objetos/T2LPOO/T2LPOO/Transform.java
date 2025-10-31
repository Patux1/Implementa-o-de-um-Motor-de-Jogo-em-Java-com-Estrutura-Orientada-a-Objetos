/**
 * Classe Transform - Componente obrigatório que define posição, rotação e escala
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class Transform extends Component {
    private Vector3D position;
    private Vector3D rotation;
    private double scale;
    
    public Transform(GameObject gameObject) {
        super(gameObject);
        this.position = new Vector3D(0, 0, 0);
        this.rotation = new Vector3D(0, 0, 0);
        this.scale = 1.0;
    }
    
    public Vector3D getPosition() { return position; }
    public Vector3D getRotation() { return rotation; }
    public double getScale() { return scale; }
    
    public void setPosition(Vector3D position) { this.position = position; }
    public void setRotation(Vector3D rotation) { this.rotation = rotation; }
    public void setScale(double scale) { this.scale = scale; }
    
    @Override
    public void inspect() {
        String gameObjectName = gameObject != null ? gameObject.getName() : "null";
        System.out.println("Component: " + getClassName());
        System.out.println("GameObject: " + gameObjectName);
        System.out.println("Posição: " + position);
        System.out.println("Rotação: " + rotation);
        System.out.println("Escala: " + scale);
    }
} 