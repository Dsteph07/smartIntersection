package intersectionSystem.model;

import intersectionSystem.messaging.Message;

import java.util.*;

public class Intersection extends Agent {
    private static int intersectionCount = 0;
    private double minX, maxX, minY, maxY;
    private double centerX;
    private double centerY;
    private Map<Entry.Direction, Double> stopLines;  // Stop lines per direction
    private Queue<Car> waitingCars;  // FIFO queue for cars waiting to pass
    private boolean isClear;
    private Thread processingThread;
    private boolean running;
    private Map<Entry.Direction, Intersection> nextIntersections; // Directions leading to other intersections
    private Map<Entry.Direction, Exit> nextExits; // Directions leading to exits
    private int numberOfCars;


    public Intersection(double minX, double minY, double maxX, double maxY) {
        super(generateIntersectionId());
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
        this.centerX=minX+50;
        this.centerY=minY+50;
        this.nextIntersections = new HashMap<>();
        this.nextExits = new HashMap<>();
        this.stopLines = new HashMap<>();
        this.waitingCars = new LinkedList<>();
        isClear=true;
        running=true;


        // Define stop lines slightly before the intersection
        double bufferDistance = 10;  // Distance before entering the intersection
        stopLines.put(Entry.Direction.NORTH, maxY+bufferDistance);
        stopLines.put(Entry.Direction.SOUTH, minY - bufferDistance);
        stopLines.put(Entry.Direction.EAST, minX - bufferDistance);
        stopLines.put(Entry.Direction.WEST, maxX + bufferDistance);
    }
    public Intersection getNextDestination(Entry.Direction direction) {
        if (nextIntersections.containsKey(direction)) {
            return nextIntersections.get(direction); // Return next intersection
        }
        return null; // No valid path
    }
    public void setNextIntersection(Entry.Direction direction, Intersection intersection) {
        nextIntersections.put(direction, intersection);
    }

    // Add a connection to an exit
    public void setNextExit(Entry.Direction direction, Exit exit) {
        nextExits.put(direction, exit);
    }

    public Map<Entry.Direction, Exit> getNextExits() {
        return nextExits;
    }

    private static String generateIntersectionId() {
        return "Intersection-" + (++intersectionCount); // Increments and assigns a unique ID
    }


    public double getStopLine(Entry.Direction direction) {
        return stopLines.get(direction);
    }

    public double getMinX(){
        return minX;
    }
    public double getMaxX(){
        return maxX;
    }
    public double getMinY(){
        return minY;
    }
    public double getMaxY(){
        return maxY;
    }


    public void addCarToQueue(Car car) {
        waitingCars.add(car);
    }

    public void giveGreenLight() {
        if (!waitingCars.isEmpty()) {
            Car nextCar = waitingCars.poll();
            nextCar.setSpeed(2);  // Allow it to move again
        }
    }


    // 🚀 NEW: Handles messages from cars
    public void handleMessage(Message message) {

        switch (message.getType()) {
            case CAR_REQUEST_TO_CROSS:
                Car carId = (Car) message.getSender();
                waitingCars.add(carId);
                processQueue();
                break;
            case CAR_LEFT_INTERSECTION:
                isClear = true;
                Entry.Direction d = (Entry.Direction) message.getPayload();
                Intersection i= getNextDestination(d);
                sendMessage(message.getSender(),new Message(Message.MessageType.NEXT_INTERSECTION,this, i));
                processQueue();
                break;
            case WHAT_LANE:
                Car car= (Car) message.getPayload();
                int lane=determineNextLane(car);
                sendMessage(message.getSender(), new Message(Message.MessageType.NEW_LANE, this, lane, car ));
                break;
            case NEW_LANE:
                int newLane= (int) message.getPayload();
                Car car2= (Car) message.getPayload2();
                if(car2.getLane()==1){
                    sendMessage(car2,new Message(Message.MessageType.GO_FORWARD,this, newLane));
                } else if (car2.getLane()==0) {
                    sendMessage(car2,new Message(Message.MessageType.TURN_RIGHT,this, newLane));
                } else if (car2.getLane()==2) {
                    sendMessage(car2,new Message(Message.MessageType.TURN_LEFT,this, newLane));
                }
                break;
        }
    }

    private void processQueue() {
        if (!isClear || waitingCars.isEmpty()) {
            return; // If intersection is not clear, do nothing (but method will be called again)
        }
        // Intersection is clear and there are waiting cars
        Car car = waitingCars.poll(); // Get the first car in queue
        isClear = false; // Block the intersection
        if(!askNextIntersectionForLane(car)){
            Entry.Direction d= determineNextDirection(car);
            switch(car.getDirection()){
                case EAST :
                    switch(d){
                        case EAST -> sendMessage(car, new Message(Message.MessageType.GO_FORWARD, this,1));
                        case NORTH -> sendMessage(car, new Message(Message.MessageType.TURN_LEFT, this,2));
                        case SOUTH -> sendMessage(car, new Message(Message.MessageType.TURN_RIGHT, this,0));
                    }
                    break;
                case WEST :
                    switch(d){
                        case WEST -> sendMessage(car, new Message(Message.MessageType.GO_FORWARD, this,1));
                        case NORTH -> sendMessage(car, new Message(Message.MessageType.TURN_RIGHT, this,0));
                        case SOUTH -> sendMessage(car, new Message(Message.MessageType.TURN_LEFT, this,2));
                    }
                    break;
                case NORTH:
                    switch(d){
                        case WEST -> sendMessage(car, new Message(Message.MessageType.TURN_LEFT, this,2));
                        case EAST -> sendMessage(car, new Message(Message.MessageType.TURN_RIGHT, this,0));
                        case NORTH-> sendMessage(car, new Message(Message.MessageType.GO_FORWARD, this,1));
                    }
                    break;
                case SOUTH:
                    switch(d){
                        case EAST -> sendMessage(car, new Message(Message.MessageType.TURN_LEFT, this,2));
                        case WEST -> sendMessage(car, new Message(Message.MessageType.TURN_RIGHT, this,0));
                        case SOUTH-> sendMessage(car, new Message(Message.MessageType.GO_FORWARD, this,1));
                    }
                    break;

            }

        }
    }
    public boolean askNextIntersectionForLane(Car car){
        Entry.Direction d= determineNextDirection(car);
        car.setNextDirection(d);
        if(nextIntersections.containsKey(d)){
            sendMessage(nextIntersections.get(d), new Message(Message.MessageType.WHAT_LANE, this,car));
            return true;
        }else return false;
    }
    public Entry.Direction determineNextDirection(Car car){
        Entry.Direction direction=null;
        if(car.getDirection()== Entry.Direction.EAST){
            switch (car.getLane()){
                case 0 -> direction=Entry.Direction.SOUTH;
                case 1 -> direction=Entry.Direction.EAST;
                case 2 -> direction= Entry.Direction.NORTH;
            }
        }
        if(car.getDirection()== Entry.Direction.WEST){
            switch (car.getLane()){
                case 0 -> direction=Entry.Direction.NORTH;
                case 1 -> direction=Entry.Direction.WEST;
                case 2 -> direction= Entry.Direction.SOUTH;
            }
        }
        if(car.getDirection()== Entry.Direction.NORTH){
            switch (car.getLane()){
                case 0 -> direction=Entry.Direction.EAST;
                case 1 -> direction=Entry.Direction.NORTH;
                case 2 -> direction= Entry.Direction.WEST;
            }
        }
        if(car.getDirection()== Entry.Direction.SOUTH){
            switch (car.getLane()){
                case 0 -> direction=Entry.Direction.WEST;
                case 1 -> direction=Entry.Direction.SOUTH;
                case 2 -> direction= Entry.Direction.EAST;
            }
        }
        return direction;
    }



    public int determineNextLane(Car car){
        int lane=1;
        Entry.Direction direction=car.getNextDirection();
        double exitX=car.getExit().getX();
        double exitY=car.getExit().getY();
        if(direction== Entry.Direction.EAST){
            if(exitY< this.centerY){
                lane=2;
            }else if (exitY > this.centerY) lane=0;
        }
        else if(direction== Entry.Direction.WEST){
            if(exitY< this.centerY){
                lane=0;
            }else if (exitY > this.centerY) lane=2;
        }
        else if(direction== Entry.Direction.NORTH){
            if(exitX< this.centerX){
                lane=2;
            }else if (exitX > this.centerX) lane=0;
        }
        else if(direction== Entry.Direction.SOUTH){
            if(exitX<centerX){
                lane=0;
            }else if (exitX > this.centerX) lane=2;
        }
        return lane;
    }


    @Override
    public void run() {
        while (running) {
            processQueue();
            try {
                Thread.sleep(100); // Small delay to prevent excessive CPU usage
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    public void stopProcessing() {
        running = false; // Stop the thread when the application shuts down
    }
}
