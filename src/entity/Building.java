package entity;

import java.util.List;

public class Building {
    private final List<Elevator> elevators;
    private final long id;
    private final int totalFloors;

    public Building(List<Elevator> elevators, long id, int totalFloors) {
        this.elevators = elevators;
        this.id = id;
        this.totalFloors = totalFloors;
    }

    public List<Elevator> getElevators() {
        return elevators;
    }

    public long getId() {
        return id;
    }
}
