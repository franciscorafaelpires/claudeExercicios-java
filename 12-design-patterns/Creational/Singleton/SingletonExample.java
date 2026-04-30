
public class SingletonExample {
    private static SingletonExample instance;

    private SingletonExample() {
        System.out.println("Connecting to Database...");
    }

    public static synchronized SingletonExample getInstance() {
        if (instance == null) {
            instance = new SingletonExample();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }

    public static void main(String[] args) {
        SingletonExample conn1 = SingletonExample.getInstance();
        SingletonExample conn2 = SingletonExample.getInstance();
        System.out.println("Are both instances the same? " + (conn1 == conn2));
    }
}
