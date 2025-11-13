package intersectionSystem.model;

import java.util.Queue;
import intersectionSystem.messaging.Message;
import java.util.LinkedList;

public abstract class Agent {
    protected String id;  // Unique identifier
    protected Queue<Message> messageQueue;  // Incoming message queue

    public Agent(String id) {
        this.id = id;
        this.messageQueue = new LinkedList<>();
    }

    // Method to send a message to another agent
    public void sendMessage(Agent recipient, Message message) {
        recipient.receiveMessage(message);
    }

    // Method to receive a message
    public void receiveMessage(Message message) {
        handleMessage(message);
    }

    // Process all messages in the queue
    public void processMessages() {
        while (!messageQueue.isEmpty()) {
            Message message = messageQueue.poll();
            handleMessage(message);
        }
    }
    public String getId() {
        return id;
    }

    // Abstract method to handle messages (implemented by subclasses)
    protected abstract void handleMessage(Message message);

    public abstract void run();
}
