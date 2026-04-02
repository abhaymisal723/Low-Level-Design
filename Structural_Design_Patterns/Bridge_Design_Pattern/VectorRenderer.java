public class VectorRenderer implements Renderer {
    @Override
    public void renderCircle(double radius) {
        System.out.println("VectorRendering circle with radius " + radius);
    }
    @Override
    public void renderRectangle(double width, double height) {
        System.out.println("VectorRendering rectangle with width " + width + " and height " + height);
    }
}