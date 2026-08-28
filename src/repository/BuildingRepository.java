package repository;

import entity.Building;

import java.util.HashMap;

public class BuildingRepository {
    private final HashMap<Long, Building> buildings;

    public BuildingRepository(HashMap<Long, Building> buildings) {
        this.buildings = buildings;
    }

    public Building getBuildingById(long buildingId) {
        return buildings.get(buildingId);
    }

    public Building saveBuilding(Building building) {
        buildings.put(building.getId(), building);
        return building;
    }
}
