package service;

import entity.Building;
import entity.Elevator;
import entity.ElevatorState;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class InitializationService {
    private BuildingService buildingService;
    Random random = new Random();

    public InitializationService(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    public void addBuilding() {
        for(int i=1;i<5;i++){
            int floorCount = random.nextInt(200);
            Building building = new Building(initializeElevators(floorCount), i, floorCount);
            buildingService.saveBuilding(building);
        }
    }

    private List<Elevator> initializeElevators(int floorCount) {
        ArrayList<Elevator> elevators = new ArrayList<>();
        for(int i=1;i<=5;i++){
            Elevator elevator = new Elevator(i, new ArrayList<Integer>(), random.nextInt(3000), new HashSet<>());
            elevator.setIdle();
            elevator.setServiceable();
            elevator.setCurrentFloor(random.nextInt(floorCount));
            elevators.add(elevator);
        }
        return elevators;
    }
}
