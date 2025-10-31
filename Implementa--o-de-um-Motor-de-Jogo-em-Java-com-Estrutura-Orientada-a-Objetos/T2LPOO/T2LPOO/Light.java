/**
 * Classe Light - Componente que define uma fonte de luz
 * Autor:  Jonas Sczesny, Cauã Patussi
 */
public class Light extends Component {
    public enum LightType {
        PONTUAL, DIRECIONAL
    }
    
    private LightType type;
    private int colorR, colorG, colorB;
    
    public Light(GameObject gameObject) {
        super(gameObject);
        this.type = LightType.PONTUAL;
        this.colorR = 255;
        this.colorG = 255;
        this.colorB = 255;
    }
    
    public Light(GameObject gameObject, LightType type, int r, int g, int b) {
        super(gameObject);
        this.type = type;
        this.colorR = r;
        this.colorG = g;
        this.colorB = b;
    }
    
    public LightType getType() { return type; }
    public int getColorR() { return colorR; }
    public int getColorG() { return colorG; }
    public int getColorB() { return colorB; }
    
    public void setType(LightType type) { this.type = type; }
    public void setColor(int r, int g, int b) {
        this.colorR = r;
        this.colorG = g;
        this.colorB = b;
    }
    
    @Override
    public void inspect() {
        String gameObjectName = gameObject != null ? gameObject.getName() : "null";
        System.out.println("Component: " + getClassName());
        System.out.println("GameObject: " + gameObjectName);
        System.out.println("Tipo: " + type);
        System.out.println("Cor RGB: (" + colorR + ", " + colorG + ", " + colorB + ")");
    }
} 