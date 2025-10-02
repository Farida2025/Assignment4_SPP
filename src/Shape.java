// Abstraction Hierarchy - Abstraction
public abstract class Shape {
    // Composition over Inheritance (The "Bridge")
    protected final Renderer renderer;

    // Constructor: Uses Dependency Injection for the Renderer
    public Shape(Renderer renderer) {
        // Preferring 'final' fields for immutability where possible (Clean Code)
        this.renderer = renderer;
    }

    // High-level operation that delegates to the implementation
    public abstract void draw();
}