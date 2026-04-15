public interface SchedulingStrategy {
    void addRequest(Elevator elevator, Request request);
    Integer getNextStop(Elevator elevator);
}