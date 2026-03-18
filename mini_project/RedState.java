package mini_project;

public class RedState implements LightState {

    public void next(TrafficLight light) {
        light.setState(new GreenState());
    }

    public String getName() {
        return "RED";
    }
}