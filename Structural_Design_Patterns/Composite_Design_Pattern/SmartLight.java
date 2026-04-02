public class SmartLight implements SmartComponent {
    @Override
    public void turnOn() {
        System.out.println("Smart light turned on");
    }
    @Override
    public void turnOff() {
        System.out.println("Smart light turned off");
    }
}