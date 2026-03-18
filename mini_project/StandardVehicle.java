package mini_project;

public class StandardVehicle extends Vehicle {

    public StandardVehicle(String id, int speed, Intersection intersection) {
        super(id, speed, intersection);
    }

    public String getType() {
        return "Car";
    }
}