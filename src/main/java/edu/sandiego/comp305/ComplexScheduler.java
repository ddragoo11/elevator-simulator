package edu.sandiego.comp305;

import java.util.ArrayList;

public class ComplexScheduler implements Scheduler {

    public void assignCall(ArrayList<Elevator> elevators, Call call) {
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
        }
    }
}
