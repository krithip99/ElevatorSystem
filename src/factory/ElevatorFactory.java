package factory;

import service.strategy.ClosestElevatorAssignStrategy;
import service.strategy.ElevatorAssignStrategy;
import service.strategy.LeastWeightElevatorAssignStrategy;

public class ElevatorFactory {
    public static ElevatorAssignStrategy getElevatorAssignStrategy() {
        return new ClosestElevatorAssignStrategy();
    }
}
