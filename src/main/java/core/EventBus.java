package core;

public class EventBus {
    public void publish(String topic, String message) {
        System.out.println("\n[EVENT-BUS] >>> TRIMITERE CĂTRE TOPIC: " + topic);
        System.out.println("[EVENT-BUS] >>> PAYLOAD: " + message + "\n");
    }
}
