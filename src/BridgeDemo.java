// Client Code
public class BridgeDemo {
    public static void main(String[] args) {
        // Instantiate the two concrete Implementors
        Renderer vectorRenderer = new VectorRenderer();
        Renderer rasterRenderer = new RasterRenderer();

        // Create a Circle with a Vector Renderer
        Shape vectorCircle = new Circle(vectorRenderer);
        vectorCircle.draw();

        // Create a Square with a Raster Renderer
        Shape rasterSquare = new Square(rasterRenderer);
        rasterSquare.draw();

    }
}