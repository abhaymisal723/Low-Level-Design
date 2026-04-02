public class CoffeeMachine implements SmartComponent {
    @Override
    public void turnOn() {
        System.out.println("Coffee machine turned on");
    }
    @Override
    public void turnOff() {
        System.out.println("Coffee machine turned off");
    }
}