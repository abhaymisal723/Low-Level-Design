public class TrafficLightContext {
    private TrafficLightState currentState;
    TrafficLightContext() {
        this.currentState = new RedState();
    }
    public void setState(TrafficLightState state) {
        this.currentState = state;
    }
    public void next() {
        currentState.next(this);
    }
}