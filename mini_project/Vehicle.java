package mini_project;

public abstract class Vehicle implements Runnable, Observer {

    protected String id;
    protected int speed;
    protected Intersection intersection;
    protected volatile boolean canMove = false;

    public Vehicle(String id, int speed, Intersection intersection) {
        this.id = id;
        this.speed = speed;
        this.intersection = intersection;
    }

    public abstract String getType();

    @Override
    public void update(LightState state) {
        canMove = state.getName().equals("GREEN");
    }

    @Override
    public void run() {
        try {
            System.out.println(getType() + " " + id + " đang tới ngã tư");

            while (!canMove) {
                Thread.sleep(500);
            }

            intersection.enter(this);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}