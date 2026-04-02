import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        AirConditioner airConditioner = new AirConditioner();
        SmartLight smartLight = new SmartLight();
        CoffeeMachine coffeeMachine = new CoffeeMachine();
        AirConditionerAdapter airConditionerAdapter = new AirConditionerAdapter(airConditioner);
        SmartLightAdapter smartLightAdapter = new SmartLightAdapter(smartLight);
        CoffeeMachineAdapter coffeeMachineAdapter = new CoffeeMachineAdapter(coffeeMachine);
        ArrayList<SmartDevice> devices = new ArrayList<SmartDevice>();
        devices.add(airConditionerAdapter);
        devices.add(smartLightAdapter);
        devices.add(coffeeMachineAdapter);
        for (SmartDevice device : devices) {
            device.turnOn();
            device.turnOff();
        }
    }
}