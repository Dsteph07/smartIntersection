package intersectionSystem.model;

public class Exit {
    private double x;
    private double y;
    private Entry.Direction direction;
    private final int id;

    public Exit(double x, double y, Entry.Direction d,int id) {
        this.x = x;
        this.y = y;
        this.direction=d;
        this.id=id;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Entry.Direction getDirection() {
        return direction;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Exit at (" + x + ", " + y + ")";
    }
}
