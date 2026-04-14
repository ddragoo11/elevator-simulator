package edu.sandiego.comp305;

import java.util.ArrayList;

public class ComplexScheduler implements Scheduler {
    private ArrayList<Call> unassignedCalls = new ArrayList<>();
    public void assignCall(ArrayList<Elevator> elevators) {
        if (unassignedCalls.isEmpty()) return;
        Call call = unassignedCalls.get(0);
        int shortestDistance = Integer.MAX_VALUE;
        Elevator closestElevator = null;
        for (Elevator elevator : elevators) {
            if (elevator.canTakeCall(call)) {
                int distance;
                if (elevator.getCurrentFloor() > call.getStartFloor()) {
                    distance = elevator.getCurrentFloor() - call.getStartFloor();
                } else {
                    distance = call.getStartFloor() - elevator.getCurrentFloor();
                }
                if (distance < shortestDistance) {

                    shortestDistance = distance;
                    closestElevator = elevator;
                }
            }
        }
        if (closestElevator != null) {
            closestElevator.takeCall(call);
            unassignedCalls.remove(0);
        }
    }
    public void loadCalls(ArrayList<Call> calls) {
        unassignedCalls.addAll(calls);
    }

    public ArrayList<Call> getUnassignedCalls() {
        return unassignedCalls;
    }
}
