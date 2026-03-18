package mini_project;

public class PriorityVehicle extends Vehicle {

    public PriorityVehicle(String id, int speed, Intersection intersection) {
        super(id, speed, intersection);
    }

    public String getType() {
        return "Ambulance";
    }

    @Override
    public void run() {
        try {
            System.out.println("🚑 " + id + " ưu tiên đi trước");
            intersection.enter(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}