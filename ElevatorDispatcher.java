import java.util.List;
import java.util.ArrayList;

public class ElevatorDispatcher {
    private static ElevatorDispatcher instance = null;
    private List<Elevator> elevators = new ArrayList<>();

    private ElevatorDispatcher() {}

    public static ElevatorDispatcher getInstance() {
        if (instance == null) {
            instance = new ElevatorDispatcher();
        }
        return instance;
    }

    public void addElevator(Elevator elevator) {
        elevators.add(elevator);
    }

    public void submitExternalRequest(int sourceFloor, Direction direction) {
        Elevator optimalElevator = findOptimalElevator(sourceFloor, direction);
        
        if (optimalElevator != null) {
            System.out.println("Assigning request to Elevator: " + optimalElevator.getId());
            Request req = new Request(sourceFloor, sourceFloor, direction);
            optimalElevator.setSchedulingStrategy(optimalElevator.getStrategy()); 
        } else {
            System.out.println("All elevators are busy or in maintenance. Please wait.");
        }
    }

    private Elevator findOptimalElevator(int floor, Direction direction) {
        Elevator bestChoice = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            // Skip elevators under maintenance
            if (elevator.getState() == ElevatorState.MAINTENANCE) {
                continue;
            }

            int distance = Math.abs(elevator.getCurrentFloor() - floor);
            if (elevator.getState() == ElevatorState.IDLE || elevator.getDirection() == direction) {
                if (distance < minDistance) {
                    minDistance = distance;
                    bestChoice = elevator;
                }
            }
        }
        return bestChoice;
    }
}