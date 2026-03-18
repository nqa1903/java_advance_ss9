package mini_project;

import java.util.Random;

public class VehicleFactory {

    private static int count = 0;

    public static Vehicle createVehicle(Intersection intersection) {
        Random rand = new Random();
        count++;

        if (rand.nextInt(5) == 0) {
            return new PriorityVehicle("A" + count, 100, intersection);
        } else {
            return new StandardVehicle("C" + count, 60, intersection);
        }
    }
}