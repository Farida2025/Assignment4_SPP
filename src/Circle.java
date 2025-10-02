// Abstraction Hierarchy - Refined Abstraction 1
public class Circle extends Shape {
    // Properties specific to a Circle (omitting for brevity)
    // private int radius; 

    public Circle(Renderer renderer) {
        super(renderer);
    }

    // Delegates the low-level work to the Renderer implementation
    @Override
    public void draw() {
        renderer.renderShape("Circle");
    }
}