package mini_project;

import java.util.ArrayList;
import java.util.List;

public class TrafficLight implements Runnable {

    private LightState state;
    private List<Observer> observers = new ArrayList<>();

    public TrafficLight() {
        this.state = new RedState();
    }

    public void setState(LightState state) {
        this.state = state;
        notifyObservers();
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(state);
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                System.out.println("🚦 Đèn: " + state.getName());
                Thread.sleep(3000);
                state.next(this);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}