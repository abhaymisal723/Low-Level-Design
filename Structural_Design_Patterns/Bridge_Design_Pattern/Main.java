public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5, new VectorRenderer());
        circle.draw();
        Shape rectangle = new Rectangle(10, 20, new RasterRenderer());
        rectangle.draw();
    }
}