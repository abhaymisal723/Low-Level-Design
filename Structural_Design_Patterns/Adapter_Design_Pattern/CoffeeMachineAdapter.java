public class CoffeeMachineAdapter implements SmartDevice {
    private CoffeeMachine coffeeMachine;
    public CoffeeMachineAdapter(CoffeeMachine coffeeMachine) {
        this.coffeeMachine = coffeeMachine;
    }
    @Override
    public void turnOn() {
        coffeeMachine.connectViaZigbee();
        coffeeMachine.startBrewing();
    }
    @Override
    public void turnOff() {
        coffeeMachine.stopBrewing();
        coffeeMachine.disconnectViaZigbee();
    }
}