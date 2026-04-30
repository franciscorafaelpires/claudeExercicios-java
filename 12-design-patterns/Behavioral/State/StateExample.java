
interface State {
    void handleRequest();
}

class OnState implements State {
    public void handleRequest() {
        System.out.println("Switching OFF...");
    }
}

class OffState implements State {
    public void handleRequest() {
        System.out.println("Switching ON...");
    }
}

class LightSwitch {
    private State state;
    public LightSwitch() { state = new OffState(); }
    public void setState(State state) { this.state = state; }
    public void press() {
        state.handleRequest();
        state = (state instanceof OnState) ? new OffState() : new OnState();
    }
}

public class StateExample {
    public static void main(String[] args) {
        LightSwitch switchLight = new LightSwitch();
        switchLight.press(); // Off -> On
        switchLight.press(); // On -> Off
        switchLight.press(); // Off -> On
    }
}
