import java.util.TreeSet;

public class LookSchedulingStrategy implements SchedulingStrategy {
    private TreeSet<Integer> upRequests = new TreeSet<>();
    private TreeSet<Integer> downRequests = new TreeSet<>();

    @Override
    public void addRequest(Elevator elevator, Request request) {
        if (request.direction == Direction.UP) {
            upRequests.add(request.destinationFloor);
        } else {
            downRequests.add(request.destinationFloor);
        }
    }

    @Override
    public Integer getNextStop(Elevator elevator) {
        Direction currentDir = elevator.getDirection();
        int currentFloor = elevator.getCurrentFloor();

        if (currentDir == Direction.UP) {
            Integer next = upRequests.ceiling(currentFloor);
            if (next != null) {
                upRequests.remove(next);
                return next;
            } else {
                if (!downRequests.isEmpty()) {
                    elevator.setState(ElevatorState.MOVING_DOWN);
                    Integer downNext = downRequests.floor(currentFloor);
                    downRequests.remove(downNext);
                    return downNext;
                }
            }
        } 
        return null; 
    }
}