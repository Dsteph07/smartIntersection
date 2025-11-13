package intersectionSystem.model;

import java.util.ArrayList;
import java.util.List;

public class Road {
    private double x,y;   // First point on the right
    private Intersection startIntersection;
    private Entry startEntry;
    private Intersection endIntersection;
    private Exit endExit;
    private Entry.Direction direction; // Enum: NORTH, SOUTH, EAST, WEST


    public Road(double x, double y, Intersection startIntersection, Intersection endIntersection, Entry.Direction direction) {
        this.x = x;
        this.y=y;
        this.startIntersection = startIntersection;
        this.endIntersection = endIntersection;
        this.direction = direction;
    }
    public Road(double x, double y, Entry startEntry, Intersection endIntersection, Entry.Direction direction) {
        this.x = x;
        this.y=y;
        this.startIntersection = null;
        this.endIntersection = endIntersection;
        this.startEntry = startEntry;
        this.endExit = null;
        this.direction = direction;
    }
    public Road(double x, double y, Intersection startIntersection, Exit endExit, Entry.Direction direction) {
        this.x = x;
        this.y=y;
        this.startIntersection = startIntersection;
        this.endIntersection = null;
        this.startEntry = null;
        this.endExit = endExit;
        this.direction = direction;
    }
    public double getX() { return this.x; }
    public double getY() { return this.y; }
    public Intersection getStartIntersection() { return startIntersection; }
    public Intersection getEndIntersection() { return endIntersection; }
    public Entry.Direction getDirection() { return direction; }
    public Entry getStartEntry() { return startEntry; }
    public Exit getEndExit() { return endExit; }

    /*@Override
    public String toString() {
        return "Road from " + startIntersection.getId() + " to " + endIntersection.getId() + " (" + direction + ")";
    }*/
}
