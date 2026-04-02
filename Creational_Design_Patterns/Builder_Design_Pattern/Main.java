public class Main {
    public static void main(String[] args) {
        Car car = new Car.CarBuilder()
            .setEngine("V8")
            .setWheels(4)
            .setSeats(5)
            .setColor("Red")
            .setSunroof(true)
            .setNavigationSystem(true)
            .build();
        System.out.println(car.toString());
    }
}