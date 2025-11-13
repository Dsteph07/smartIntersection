package intersectionSystem.messaging;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class MessageBus {
    private static final BlockingQueue<Message> messages = new LinkedBlockingQueue<>();

    public static void sendMessage(Message message) {
        messages.offer(message);
    }

    public static Message receiveMessage() {
        return messages.poll();
    }
}
