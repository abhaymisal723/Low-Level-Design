public class Main {
    public static void main(String[] args) {
        CompositeSmartComponent room1 = new CompositeSmartComponent();
        room1.addComponent(new AirConditioner());
        room1.addComponent(new SmartLight());
        room1.addComponent(new CoffeeMachine());
        System.out.println("Room 1");
        room1.turnOn();
        room1.turnOff();

        CompositeSmartComponent room2 = new CompositeSmartComponent();
        room2.addComponent(new AirConditioner());
        room2.addComponent(new SmartLight());
        System.out.println("Room 2");
        room2.turnOn();
        room2.turnOff();

        CompositeSmartComponent house = new CompositeSmartComponent();
        house.addComponent(room1);
        house.addComponent(room2);
        System.out.println("House");
        house.turnOn();
        house.turnOff();
    }
}