
public class Elevator {
    private int id;
    private int currentFloor;
    private ElevatorState state;
    private Direction direction;
   
    private final int MAX_WEIGHT_KG;
    private int currentWeight;
    
    private Door door;
    private Alarm alarm;
    
    private SchedulingStrategy schedulingStrategy;

    public Elevator(int id, int maxWeightKg, SchedulingStrategy strategy) {
        this.id = id;
        this.MAX_WEIGHT_KG = maxWeightKg;
        this.currentWeight = 0;
        this.currentFloor = 0;
        this.state = ElevatorState.IDLE;
        this.direction = Direction.NONE;
        this.door = new Door();
        this.alarm = new Alarm();
        this.schedulingStrategy = strategy;
    }

    public void setSchedulingStrategy(SchedulingStrategy strategy) {
        this.schedulingStrategy = strategy;
    }

    public void setState(ElevatorState state) {
        this.state = state;
    }

    public ElevatorState getState() {
        return state;
    }

    public boolean addPassengers(int weightAdded) {
        if (this.currentWeight + weightAdded > MAX_WEIGHT_KG) {
            System.out.println("Overweight limit! Door will not close.");
            alarm.trigger();
            door.keepOpen();
            return false;
        }
        this.currentWeight += weightAdded;
        door.close();
        return true;
    }

    public void removePassengers(int weightRemoved) {
        this.currentWeight = Math.max(0, this.currentWeight - weightRemoved);
        alarm.stop();
    }

    public void pressInternalPanel(int destinationFloor) {
        if (this.state == ElevatorState.MAINTENANCE) {
            System.out.println("Elevator is under maintenance.");
            return;
        }
        Direction dir = (destinationFloor > currentFloor) ? Direction.UP : Direction.DOWN;
        Request req = new Request(currentFloor, destinationFloor, dir);
        schedulingStrategy.addRequest(this, req);
    }
    
    public void move() {
        Integer nextFloor = schedulingStrategy.getNextStop(this);
        if (nextFloor != null) {
            this.currentFloor = nextFloor;
            System.out.println("Elevator " + id + " arrived at floor " + nextFloor);
        } else {
            this.state = ElevatorState.IDLE;
            this.direction = Direction.NONE;
        }
    }

    public int getId() { 
        return id; 
    }

    public SchedulingStrategy getStrategy() { 
        return schedulingStrategy; 
    }

    public int getCurrentFloor() { 
        return currentFloor; 
    }
    
    public Direction getDirection() { 
        return direction; 
    }

    
}



