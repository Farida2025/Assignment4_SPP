// Implementation Hierarchy - Concrete Implementor 2
public class RasterRenderer implements Renderer {
    @Override
    public void renderShape(String shapeType) {
        System.out.println("Rendering " + shapeType + " as **pixels** (rasterized).");
    }
}