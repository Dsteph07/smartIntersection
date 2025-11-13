package intersectionSystem.model;

public class Lane {
    private String id;
    private Entry.Direction direction;  // Direction of the lane
    private int laneNumber; // 0 (Left), 1 (Middle), 2 (Right)

    public Lane(String id, Entry.Direction direction, int laneNumber) {
        this.id = id;
        this.direction = direction;
        this.laneNumber = laneNumber;
    }

    public String getId() {
        return id;
    }

    public Entry.Direction getDirection() {
        return direction;
    }

    public int getLaneNumber() {
        return laneNumber;
    }
    public void addCar(Car c){

    }
}
