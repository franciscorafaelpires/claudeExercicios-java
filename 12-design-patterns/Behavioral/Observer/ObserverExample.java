
import java.util.*;

interface Observer {
    void update(String message);
}

class User implements Observer {
    private String name;
    public User(String name) { this.name = name; }
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class NewsChannel {
    private List<Observer> observers = new ArrayList<>();

    public void subscribe(Observer o) { observers.add(o); }
    public void unsubscribe(Observer o) { observers.remove(o); }

    public void notifyObservers(String news) {
        for (Observer o : observers) o.update(news);
    }
}

public class ObserverExample {
    public static void main(String[] args) {
        NewsChannel channel = new NewsChannel();
        User u1 = new User("Alice");
        User u2 = new User("Bob");

        channel.subscribe(u1);
        channel.subscribe(u2);
        channel.notifyObservers("Breaking News: Design Patterns are awesome!");
    }
}
