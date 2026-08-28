package dto;

import entity.Elevator;

public class ElevatorDto {

    private long id;

    public long getId() {
        return id;
    }

    public static ElevatorDto convertToElevatorDto(Elevator elevatorToAssign) {
        ElevatorDto elevatorDto = new ElevatorDto();
        elevatorDto.id = elevatorToAssign.getId();

        return elevatorDto;
    }
}
