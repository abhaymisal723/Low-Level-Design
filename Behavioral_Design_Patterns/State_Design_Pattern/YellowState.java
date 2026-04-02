public class YellowState implements TrafficLightState {
    @Override
    public void next(TrafficLightContext context) {
        System.out.println("Switching from Yellow State to Red State");
        context.setState(new RedState());
    }
    @Override
    public String getColor() {
        return "YELLOW";
    }
}