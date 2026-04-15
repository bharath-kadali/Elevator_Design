public class Floor {
    private int floorNumber;
    private boolean isUnderMaintenance;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.isUnderMaintenance = false;
    }

    public void setMaintenance(boolean status) {
        this.isUnderMaintenance = status;
    }

    public void pressExternalButton(Direction direction) {
        if (isUnderMaintenance) {
            System.out.println("Floor " + floorNumber + " is under maintenance. Button disabled.");
            return;
        }
        System.out.println("External button pressed at floor " + floorNumber + " for " + direction);
        ElevatorDispatcher.getInstance().submitExternalRequest(floorNumber, direction);
    }
}