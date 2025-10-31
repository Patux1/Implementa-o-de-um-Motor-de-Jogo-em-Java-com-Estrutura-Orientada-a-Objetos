/**
 * Classe Mesh - Componente que define uma malha 3D
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class Mesh extends Component {
    private String meshName;
    private String materialName;
    
    public Mesh(GameObject gameObject) {
        super(gameObject);
        this.meshName = "Default Mesh";
        this.materialName = "Default Material";
    }
    
    public Mesh(GameObject gameObject, String meshName, String materialName) {
        super(gameObject);
        this.meshName = meshName;
        this.materialName = materialName;
    }
    
    public String getMeshName() { return meshName; }
    public String getMaterialName() { return materialName; }
    
    public void setMeshName(String meshName) { this.meshName = meshName; }
    public void setMaterialName(String materialName) { this.materialName = materialName; }
    
    @Override
    public void inspect() {
        String gameObjectName = gameObject != null ? gameObject.getName() : "null";
        System.out.println("Component: " + getClassName());
        System.out.println("GameObject: " + gameObjectName);
        System.out.println("Nome da Malha: " + meshName);
        System.out.println("Nome do Material: " + materialName);
    }
} 