package intersectionSystem.model;

import intersectionSystem.App;
import intersectionSystem.messaging.Message;
import intersectionSystem.messaging.MessageBus;
import intersectionSystem.messaging.Message.MessageType;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import intersectionSystem.model.Intersection;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.io.File;
import java.util.List;
import java.util.Map;

public class Car extends Agent {
    private static int carCount = 0;
    private ImageView carView;
    private Image image;
    private double speed;
    private Entry.Direction direction;
    private Entry.Direction nextDirection;
    private Intersection currentIntersection;
    private boolean waiting;
    //private Intersection waitingAt;
    private Exit exit;
    private int lane;
    private int nextLane;
    private Pane root;   // Reference to the UI pane
    private List<Car> allCars;
    private static final double MIN_DISTANCE = 30;  // Stopping distance
    private static final double DEFAULT_SPEED = 3;
    private boolean forceStart;
    private boolean turningLeft = false;
    private boolean turningRight=false;
    private int turnAngle = 0;
    private double targetLanePosition;
    private long waitStartTime; // Time when the car stops at the intersection
    private long totalWaitTime = 0; // Accumulated wait time at intersections




    public Car(Entry.Direction direction, Exit exit, Intersection intersection, List<Car> allCars, Pane root) {
        super(generateCarId());
        this.direction = direction;
        this.nextDirection=null;
        this.nextLane=-1;
        this.speed = DEFAULT_SPEED;
        this.waiting = false;
        this.currentIntersection=intersection;
        this.allCars=allCars;
        this.exit= exit;
        forceStart=false;
        determineLane();
        loadImage("images/car.png");
        this.carView = new ImageView(image);
        carView.setFitWidth( 12);
        carView.setFitHeight(20);
        forceStart=false;
        this.root = root;
    }

    public void loadImage(String imagePath) {
        File file = new File(imagePath);
        if (file.exists()) {
            this.image = new Image(file.toURI().toString());
        } else {
            System.err.println("Image file not found: " + imagePath);
            this.image = null; // Handle missing images gracefully
        }
    }
    private static String generateCarId() {
        return "Car-" + (++carCount); // Increments and assigns a unique ID
    }

    public  void determineLane(){
        int lane=1;
        double minX=currentIntersection.getMinX();
        double minY=currentIntersection.getMinY();
        double maxX=currentIntersection.getMaxX();
        double maxY=currentIntersection.getMaxY();
        switch(direction){
            case WEST -> {
                if(exit.getX()>minX && exit.getY()<minY) lane=0;
                if(exit.getX()>minX && exit.getY()>minY)lane=2;
            }
            case EAST -> {
                if(exit.getX()<maxX && exit.getY()<minY) lane=2;
                if(exit.getX()<maxX && exit.getY()>minY)lane=0;
            }
            case NORTH -> {
                if(exit.getX()<minX && exit.getY()>minY) lane=2;
                if(exit.getX()>minX && exit.getY()>minY)lane=0;
            }
            case SOUTH -> {
                if(exit.getX()>minX && exit.getY()<maxY) lane=2;
                if(exit.getX()<minX && exit.getY()<maxY)lane=0;
            }
        }
        this.lane=lane;
    }
    private void prepareTurn(int angle, double interX, double interY,int lane) {
        turnAngle = angle;
        this.lane=lane;
        if(angle==90){
            turningLeft = true;
            switch(direction){
                case EAST -> targetLanePosition=interX+102-(16*(lane+1));
                case WEST -> targetLanePosition=interX+(16*lane+1);
                case NORTH -> targetLanePosition=interY+lane*16;
                case SOUTH -> targetLanePosition=interY+102-(16*(lane+1));
            }
        }
        if(angle==-90){
            turningRight=true;
            switch(direction){
                case EAST -> targetLanePosition=interX+4+(16*(lane));
                case WEST -> targetLanePosition=interX+88-(18*(lane));
                case NORTH -> targetLanePosition=interY+88-(18*(lane));
                case SOUTH -> targetLanePosition=interY+(16*lane);
            }
        }
    }
    private Car findCarInFront() {
        Car closestCar = null;
        double minDist = Double.MAX_VALUE;

        for (Car other : allCars) {
            if (other == this || other.direction != this.direction || other.currentIntersection!=this.currentIntersection || other.getLane()!=this.getLane()) continue;

            boolean inFront = switch (direction) {
                case NORTH -> other.getCarView().getY() < this.carView.getY();
                case SOUTH -> other.getCarView().getY() > this.carView.getY();
                case EAST  -> other.getCarView().getX() > this.carView.getX();
                case WEST  -> other.getCarView().getX() < this.carView.getX();
            };

            if (inFront) {
                double distance = calculateDistance(other);
                if (distance < minDist) {
                    minDist = distance;
                    closestCar = other;
                }
            }
        }
        return closestCar;
    }

    private double calculateDistance(Car other) {
        return switch (direction) {
            case NORTH, SOUTH -> Math.abs(this.carView.getY() - other.getCarView().getY());
            case EAST, WEST   -> Math.abs(this.carView.getX() - other.getCarView().getX());
        };
    }

    public int getLane(){
        return this.lane;
    }

    public Entry.Direction getDirection() {
        return direction;
    }
    public void setNextLane(int lane){
        this.nextLane=lane;
    }
    public void setSpeed(int speed){
        this.speed=speed;
    }
    public void setcurrentIntersection(Intersection intersection) {
        this.currentIntersection = intersection;
    }

    public void setNextDirection(Entry.Direction d){
        this.nextDirection=d;
    }
    public Entry.Direction getNextDirection(){
        return this.nextDirection;
    }
    public void changeLane(int targetLane) {
        if (this.lane == targetLane) {
            return; // No need to change lanes
        }

        //System.out.println("🚗 Changing lane from " + lane + " to " + targetLane);

        double laneWidth = 18; // Adjust this value based on how wide your lanes are
        double targetPosition;

        switch(direction){
            case NORTH:
                targetPosition= carView.getX() + (lane - targetLane) *laneWidth;
                animateLaneChange(targetPosition, true);
                break;
            case SOUTH:
                targetPosition= carView.getX() + (targetLane - lane) *laneWidth;
                animateLaneChange(targetPosition, true);
                break;
            case EAST:
                targetPosition= carView.getY() + (lane - targetLane) *laneWidth;
                animateLaneChange(targetPosition, false);
                break;
            case WEST:
                targetPosition= carView.getY() + (targetLane - lane) *laneWidth;
                animateLaneChange(targetPosition, false);
                break;
        }
        this.lane = targetLane; // Update lane after animation
    }

    private void animateLaneChange(double targetPosition, boolean isVertical) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(500),
                        new KeyValue(isVertical ? carView.xProperty() : carView.yProperty(), targetPosition)
                )
        );
        timeline.setCycleCount(1);
        timeline.play();
    }

    public long getTotalWaitTime() {
        return totalWaitTime;
    }


    public Exit getExit(){
        return this.exit;
    }

    public void run() {
        if (waiting) return;
        Car carInFront = findCarInFront();
        if (carInFront != null) {
            double distance = calculateDistance(carInFront);
            if (distance < MIN_DISTANCE) {
                speed = 0;  // Stop the car
                waiting=true;
            } else {
                speed = DEFAULT_SPEED;  // Resume movement if road is clear
            }
        } else {
            speed = DEFAULT_SPEED;  // Resume movement if no car is in front
        }
        if (currentIntersection != null && !forceStart) {
            double stopLine = currentIntersection.getStopLine(direction);
            waiting = switch (direction) {
                case NORTH -> carView.getY() <= stopLine;
                case SOUTH -> carView.getY() + carView.getFitWidth() >= stopLine;
                case EAST -> carView.getX() + carView.getFitWidth() >= stopLine;
                case WEST -> carView.getX() <= stopLine;
            };

        }

        if(waiting){
            sendMessage(currentIntersection,new Message(MessageType.CAR_REQUEST_TO_CROSS,this));
            waitStartTime = System.currentTimeMillis(); // Record time
        }
        if(!waiting){
            switch (direction) {
                case NORTH -> carView.setY(carView.getY()-speed);
                case SOUTH -> carView.setY(carView.getY()+speed);
                case EAST  -> carView.setX(carView.getX()+speed);
                case WEST  -> carView.setX(carView.getX()-speed);
            }
        }
        if (currentIntersection != null && hasExitedIntersection(carView.getX(), carView.getY()) && forceStart) {
            sendMessage(currentIntersection, new Message(MessageType.CAR_LEFT_INTERSECTION, this, this.direction ));
        }

        if (turningLeft && hasReachedTargetLane()) {
            waiting=true;
            turnLeft();
        }
        if (turningRight && hasReachedTargetLane()) {
            waiting=true;
            turnRight();
        }

        // Check if the car has reached its assigned exit
        if (exit != null && hasReachedExit()) {
            notifyExitReached();
        }
    }

    private boolean hasExitedIntersection(double x, double y) {
        boolean exit=false;
        switch (direction) {
            case NORTH -> exit = y < currentIntersection.getMinY();
            case SOUTH -> exit = y > currentIntersection.getMaxY();
            case EAST  -> exit = x > currentIntersection.getMaxX();
            case WEST  -> exit = x < currentIntersection.getMinX();
        }
        return exit;
    }

    // Helper method to check if the car has reached its exit
    private boolean hasReachedExit() {
        switch(this.exit.getDirection()){
            case WEST:{
                if(carView.getX()< exit.getX() && direction== Entry.Direction.WEST) {
                    return true;
                };
                break;
            }
            case EAST:{
                if(carView.getX() > exit.getX() && direction== Entry.Direction.NORTH){
                    return true;
                }
                break;
            }
            case NORTH:{
                if(carView.getY()< exit.getY() && direction== Entry.Direction.NORTH){
                    return true;
                }
                break;
            }
            case SOUTH:{
                if(carView.getY()> exit.getY() && direction== Entry.Direction.SOUTH){
                    return true;
                }
                break;
            }
        }
        return false;
    }

    private boolean hasReachedTargetLane() {
        if (direction == Entry.Direction.NORTH || direction == Entry.Direction.SOUTH) {
            return Math.abs(carView.getY() - targetLanePosition) < 2;  // Close enough to center

        } else {
            return Math.abs(carView.getX() - targetLanePosition) < 2;
        }
    }

    // Notify system that the car has exited
    private void notifyExitReached() {
        // Send a message or trigger removal of the car
        this.removeFromSimulation();
    }

    // Remove car from simulation
    private void removeFromSimulation() {
        Platform.runLater(() -> {
            allCars.remove(this); // Remove from the list
            root.getChildren().remove(this.carView); // Remove from UI
            //System.out.println("🚗 Car " + this.getId() + " exited and was removed.");
        });
    }
    private void turnRight() {
        rotate(90);

    }
    private void turnLeft() {
        //System.out.println("🚗 Turning Left into lane ");
        rotate(-90);
    }
    private void rotate(int degrees) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(500), new KeyValue(carView.rotateProperty(), carView.getRotate() + degrees))
        );
        timeline.setCycleCount(1);
        timeline.play();

        timeline.setOnFinished(event -> {
            this.direction=nextDirection;
            nextDirection=null;
            waiting = false;  // Car is no longer waiting at the intersection
            turningLeft=false;
            turningRight=false;
            //System.out.println("✅ Turn complete. New direction: " + direction);
        });
    }
    protected void handleMessage(Message message) {
        switch (message.getType()) {
            case GO_FORWARD:
                long waitEndTime = System.currentTimeMillis(); // Record end time
                totalWaitTime += (waitEndTime - waitStartTime); // Add to total wait time
                nextLane= (int)message.getPayload();
                changeLane(nextLane);
                speed=2;
                waiting=false;
                forceStart=true;
                break;
            case TURN_LEFT:
                    long waitEndTime2 = System.currentTimeMillis(); // Record end time
                    totalWaitTime += (waitEndTime2 - waitStartTime); // Add to total wait time
                    int lane=(int) message.getPayload();
                    Intersection i= (Intersection) message.getSender();
                    double X=i.getMinX();
                    double Y=i.getMinY();
                    prepareTurn(90,X,Y,lane);
                    waiting=false;
                    forceStart=true;
                break;
            case TURN_RIGHT :
                long waitEndTime3 = System.currentTimeMillis(); // Record end time
                totalWaitTime += (waitEndTime3 - waitStartTime); // Add to total wait time
                int lane2=(int) message.getPayload();
                Intersection i2= (Intersection) message.getSender();
                double X2=i2.getMinX();
                double Y2=i2.getMinY();
                prepareTurn(-90,X2,Y2,lane2);
                waiting=false;
                forceStart=true;
                break;
            case NEXT_INTERSECTION:
                Intersection i3= (Intersection) message.getPayload();
                currentIntersection= i3;
                waiting=false;
                forceStart=false;
                break;
        }
    }

    /*public void exitIntersection() {
        if (currentIntersection != null) {
            currentIntersection.handleMessage(new Message(this, "CAR_EXITED"));
        }
    }*/

    public ImageView getCarView() { return carView; }
}
