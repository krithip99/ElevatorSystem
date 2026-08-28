package service;

import dto.ElevatorDto;
import entity.Building;
import entity.Elevator;
import exception.BuildingDoesNotExistException;
import factory.ElevatorFactory;
import repository.BuildingRepository;
import service.strategy.ElevatorAssignStrategy;

public class BuildingService {
    private ElevatorAssignStrategy elevatorAssignStrategy;
    private final BuildingRepository buildingRepository;

    public BuildingService(BuildingRepository buildingRepository) {
        elevatorAssignStrategy = ElevatorFactory.getElevatorAssignStrategy();
        this.buildingRepository = buildingRepository;
    }

    public synchronized ElevatorDto assignElevator(int pickUpFloor, long buildingId) {
        Elevator elevatorToAssign = elevatorAssignStrategy.assignElevator(getBuildingById(buildingId), pickUpFloor);
        elevatorToAssign.getPendingRequest().add(pickUpFloor);
        return ElevatorDto.convertToElevatorDto(elevatorToAssign);
    }

    private Building getBuildingById(long buildingId) {
        //Get Building from BuildingRepo
        Building building = buildingRepository.getBuildingById(buildingId);
        if(building == null){
            throw new BuildingDoesNotExistException("Building with ID " + buildingId + " does not exist");
        }
        return building;
    }

    public Building saveBuilding(Building building) {
        // Save building logic here
        buildingRepository.saveBuilding(building);
        return building;
    }
}
