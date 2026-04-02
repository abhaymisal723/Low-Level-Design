public class GreenState implements TrafficLightState {
    @Override
    public void next(TrafficLightContext context) {
        System.out.println("Switching from Green State to Yellow State");
        context.setState(new YellowState());
    }
    @Override
    public String getColor() {
        return "GREEN";
    }
}