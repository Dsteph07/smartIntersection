package intersectionSystem.messaging;

import intersectionSystem.model.Agent;

public class Message {
    public enum MessageType {
        CAR_REQUEST_TO_CROSS,
        CAR_LEFT_INTERSECTION,
        NEXT_INTERSECTION,
        GO_FORWARD,
        TURN_LEFT,
        TURN_RIGHT,
        WHAT_LANE,
        NEW_LANE


    }

    private MessageType type;
    private Agent sender;
    private Agent receiver;
    private Object payload1;
    private Object payload2;

    public Message(MessageType type, Agent sender) {
        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        //this.payload1 = payload;
    }
    public Message(MessageType type, Agent sender, Object payload) {
        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        this.payload1 = payload;
    }
    public Message(MessageType type, Agent sender, Object payload1, Object payload2) {
        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        this.payload1 = payload1;
        this.payload2 = payload2;
    }

    public MessageType getType() { return type; }
    public Agent getSender() { return sender; }
    public Agent getReceiver() { return receiver; }
    public Object getPayload() { return payload1; }
    public Object getPayload2() { return payload2; }

}
