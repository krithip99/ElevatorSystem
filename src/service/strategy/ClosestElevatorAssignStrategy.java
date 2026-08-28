package service.strategy;

import entity.Building;
import entity.Elevator;

public class ClosestElevatorAssignStrategy implements ElevatorAssignStrategy {
    @Override
    public Elevator assignElevator(Building building, int pickUpFloor) {
        // Implement the logic to find the closest elevator to the pickUpFloor
        // This is a placeholder implementation and should be replaced with actual logic
        Elevator closestElevator = null;
        int minDistance = Integer.MAX_VALUE;

        for(Elevator elevator : building.getElevators()){
            int distance = Math.abs(elevator.getCurrentFloor() - pickUpFloor);
            if(distance < minDistance){
                minDistance = distance;
                closestElevator = elevator;
            }
        }

        return closestElevator;
    }
}
