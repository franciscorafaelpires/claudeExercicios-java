package solid.isp;

interface Worker {
    void work();
    void eat();
}

class Human implements Worker {
    public void work() { System.out.println("Human working..."); }
    public void eat() { System.out.println("Human eating..."); }
}

class Robot implements Worker {
    public void work() { System.out.println("Robot working..."); }
    // VIOLATION: Robot cannot eat, but is forced to implement eat()
    public void eat() {
        throw new UnsupportedOperationException("Robots don't eat!");
    }
}

public class WorkerBefore {
    public static void main(String[] args) {
        Worker robot = new Robot();
        robot.work();
        try {
            robot.eat();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
