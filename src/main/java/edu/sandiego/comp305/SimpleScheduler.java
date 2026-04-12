package edu.sandiego.comp305;

import java.util.ArrayList;

public class SimpleScheduler implements Scheduler {

    public void assignCall(ArrayList<Elevator> elevators, Call call) {
        for (Elevator elevator : elevators) {
            if (elevator.canTakeCall(call)) {
                elevator.takeCall(call);
                return;
            }
        }
    }
}
