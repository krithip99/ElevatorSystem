package service.strategy;

import entity.Building;
import entity.Elevator;

public class LeastWeightElevatorAssignStrategy implements ElevatorAssignStrategy {
    @Override
    public Elevator assignElevator(Building building, int pickUpFloor) {
        // Implement the logic to assign the elevator with the least weight
        Elevator leastWeightElevator = null;
        int minWeight = Integer.MAX_VALUE;

        for(Elevator elevator : building.getElevators()){
            if(elevator.getCurrentWeight() < minWeight){
                minWeight = elevator.getCurrentWeight();
                leastWeightElevator = elevator;
            }
        }

        return leastWeightElevator;
    }
}
