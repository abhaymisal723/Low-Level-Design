public class Rectangle extends Shape {
    private double width, height;
    public Rectangle(double width, double height, Renderer renderer) {
        super(renderer);
        this.width = width;
        this.height = height;
    }
    @Override
    public void draw() {
        renderer.renderRectangle(width, height);
    }
}