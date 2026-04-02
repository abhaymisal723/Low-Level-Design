public class RasterRenderer implements Renderer {
    @Override
    public void renderCircle(double radius) {
        System.out.println("RasterRendering circle with radius " + radius);
    }
    @Override
    public void renderRectangle(double width, double height) {
        System.out.println("RasterRendering rectangle with width " + width + " and height " + height);
    }
}