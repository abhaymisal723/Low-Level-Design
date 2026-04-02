public class RedState implements TrafficLightState {
    @Override
    public void next(TrafficLightContext context) {
        System.out.println("Switching from Red State to Green State");
        context.setState(new GreenState());
    }
    @Override
    public String getColor() {
        return "RED";
    }
}