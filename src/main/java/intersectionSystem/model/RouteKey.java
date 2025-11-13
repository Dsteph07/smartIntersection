package intersectionSystem.model;

import java.util.Objects;

public class RouteKey {
    private Entry.Direction currentDirection;
    private Entry.Direction exitDirection;

    public RouteKey(Entry.Direction currentDirection, Entry.Direction exitDirection) {
        this.currentDirection = currentDirection;
        this.exitDirection = exitDirection;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RouteKey key = (RouteKey) obj;
        return currentDirection == key.currentDirection && exitDirection == key.exitDirection;
    }

    @Override
    public int hashCode() {
        return Objects.hash(currentDirection, exitDirection);
    }
}

