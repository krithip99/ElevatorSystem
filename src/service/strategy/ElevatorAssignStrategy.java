package service.strategy;

import entity.Building;
import entity.Elevator;

public interface ElevatorAssignStrategy {
    Elevator assignElevator(Building building, int pickUpFloor);
}
