package entity;

import java.util.HashSet;
import java.util.List;

public class Elevator {
    private final long id;
    private ElevatorState elevatorState;
    private ServiceState serviceState;
    private int currentFloor;
    private Direction direction;
    private final List<Integer> pendingRequest;
    private final int capacity;
    private int currentWeight;

    public HashSet<Integer> getFloorUnServiced() {
        return floorUnServiced;
    }

    private final HashSet<Integer> floorUnServiced;

    public Elevator(long id, List<Integer> pendingRequest, int capacity, HashSet<Integer> floorsUnServiced) {
        this.id = id;
        this.pendingRequest = pendingRequest;
        this.capacity = capacity;
        this.floorUnServiced = floorsUnServiced;
    }

    public long getId() {
        return id;
    }

    public ElevatorState getElevatorState() {
        return elevatorState;
    }

    public ServiceState getServiceState() {
        return serviceState;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public List<Integer> getPendingRequest() {
        return pendingRequest;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public void setCurrentWeight(int currentWeight) {
        this.currentWeight = currentWeight;
    }

    public void setIdle() {
        this.elevatorState = ElevatorState.IDLE;
    }

    public void setServiceable() {
        this.serviceState = ServiceState.SERVICEABLE;
    }
}
