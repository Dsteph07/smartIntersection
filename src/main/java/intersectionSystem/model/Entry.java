package intersectionSystem.model;

import java.util.LinkedList;
import java.util.Queue;

public class Entry {
    public enum Direction {NORTH, SOUTH, EAST, WEST}

    private double x, y;  // Right Point of the entry
    private Direction direction;
    private Road road;  // Road this entry is part of
    private Queue<Car> waitingCars;  // Cars waiting to spawn
    private Intersection nextIntersection;
    private final int id;

    public Entry(double x1, double y1, Direction direction, Intersection next, int id) {
        this.x = x1;
        this.y = y1;
        this.direction = direction;
        this.waitingCars = new LinkedList<>();
        this.nextIntersection= next;
        this.id=id;
    }

    /**
     * Attempts to spawn a car in the correct lane.
     */
    /*public boolean spawnCar(Car car, Road r, int lane) {

    }*/

    /**
     * Checks if a car from the queue can spawn.
     */
    public Intersection getNextIntersection(){
        return nextIntersection;
    }
    public void checkQueue() {
        if (!waitingCars.isEmpty()) {
            Car car = waitingCars.peek();
            /*if (spawnCar(car)) {
                waitingCars.poll();
            }*/
        }
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public Direction getDirection() { return direction; }
    public Road getRoad() { return road; }

    public int getId() {
        return id;
    }
}
