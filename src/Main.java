import controller.BuildingController;
import dto.ElevatorDto;
import entity.Building;
import entity.Elevator;
import repository.BuildingRepository;
import service.BuildingService;
import service.InitializationService;

import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BuildingService buildingService = new BuildingService(new BuildingRepository(new HashMap<Long, Building>()));
        BuildingController buildingController = new BuildingController(buildingService);

        InitializationService initializationService = new InitializationService(buildingService);
        initializationService.addBuilding();

        // Example usage
        try {
            ElevatorDto assigedElevator = buildingController.assignElevator(5, 1);
            System.out.println("Assigned Elevator ID: " + assigedElevator.getId());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}