package mini_project;

public class YellowState implements LightState {

    public void next(TrafficLight light) {
        light.setState(new RedState());
    }

    public String getName() {
        return "YELLOW";
    }
}