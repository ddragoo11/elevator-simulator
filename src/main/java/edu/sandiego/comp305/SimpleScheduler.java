package edu.sandiego.comp305;

import java.util.ArrayList;

public class SimpleScheduler implements Scheduler {
    private ArrayList<Call> unassignedCalls = new ArrayList<>();

    public void assignCall(ArrayList<Elevator> elevators) {
        if (unassignedCalls.isEmpty()) return;
        Call call = unassignedCalls.get(0);
        for (Elevator elevator : elevators) {
            if (elevator.canTakeCall(call)) {
                elevator.takeCall(call);
                unassignedCalls.remove(0);
                return;
            }
        }
    }

    public void loadCalls(ArrayList<Call> calls) {
        unassignedCalls.addAll(calls);
    }

    public ArrayList<Call> getUnassignedCalls() {
        return unassignedCalls;
    }
}
