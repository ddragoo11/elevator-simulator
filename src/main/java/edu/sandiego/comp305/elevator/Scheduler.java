package edu.sandiego.comp305.elevator;

import java.util.ArrayList;

public interface Scheduler {

    void assignCall(ArrayList<Elevator> elevators, Call call);
}
