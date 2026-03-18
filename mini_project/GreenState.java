package mini_project;

public class GreenState implements LightState {

    public void next(TrafficLight light) {
        light.setState(new YellowState());
    }

    public String getName() {
        return "GREEN";
    }
}
