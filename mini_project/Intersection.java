package mini_project;

import java.util.concurrent.locks.ReentrantLock;

public class Intersection {

    private final ReentrantLock lock = new ReentrantLock();

    public void enter(Vehicle v) {
        try {
            if (lock.tryLock()) {
                System.out.println(v.getType() + " " + v.id + " đang qua ngã tư...");
                Thread.sleep(2000);
                System.out.println(v.getType() + " " + v.id + " đã qua");
            } else {
                System.out.println(v.getType() + " " + v.id + " đang chờ...");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}