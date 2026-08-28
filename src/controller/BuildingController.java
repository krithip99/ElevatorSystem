package controller;

import dto.ElevatorDto;
import service.BuildingService;

public class BuildingController {
    private BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    public ElevatorDto assignElevator(int pickUpFloor, int buildingId){
        return buildingService.assignElevator(pickUpFloor, buildingId);
    }
}
