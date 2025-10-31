/**
 * Classe Camera - Componente que define uma câmera
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class Camera extends Component {
    public enum ProjectionType {
        PERSPECTIVA, PARALELA
    }
    
    private ProjectionType projectionType;
    private double viewAngle;
    private double nearClippingPlane;
    private double farClippingPlane;
    
    public Camera(GameObject gameObject) {
        super(gameObject);
        this.projectionType = ProjectionType.PERSPECTIVA;
        this.viewAngle = 60.0;
        this.nearClippingPlane = 0.1;
        this.farClippingPlane = 100.0;
    }
    
    public Camera(GameObject gameObject, ProjectionType projectionType, double viewAngle, 
                  double nearClippingPlane, double farClippingPlane) {
        super(gameObject);
        this.projectionType = projectionType;
        this.viewAngle = viewAngle;
        this.nearClippingPlane = nearClippingPlane;
        this.farClippingPlane = farClippingPlane;
    }
    
    public ProjectionType getProjectionType() { return projectionType; }
    public double getViewAngle() { return viewAngle; }
    public double getNearClippingPlane() { return nearClippingPlane; }
    public double getFarClippingPlane() { return farClippingPlane; }
    
    public void setProjectionType(ProjectionType projectionType) { this.projectionType = projectionType; }
    public void setViewAngle(double viewAngle) { this.viewAngle = viewAngle; }
    public void setNearClippingPlane(double nearClippingPlane) { this.nearClippingPlane = nearClippingPlane; }
    public void setFarClippingPlane(double farClippingPlane) { this.farClippingPlane = farClippingPlane; }
    
    @Override
    public void inspect() {
        String gameObjectName = gameObject != null ? gameObject.getName() : "null";
        System.out.println("Component: " + getClassName());
        System.out.println("GameObject: " + gameObjectName);
        System.out.println("Tipo de Projeção: " + projectionType);
        System.out.println("Ângulo de Vista: " + viewAngle);
        System.out.println("Plano de Recorte Próximo: " + nearClippingPlane);
        System.out.println("Plano de Recorte Distante: " + farClippingPlane);
    }
} 