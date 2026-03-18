package edu.sandiego.comp305.elevator;

import java.util.ArrayList;

public abstract class Elevator {

    int currentFloor;
    String direction;
    int occupancy;
    ArrayList<Call> assignedCalls;

    abstract boolean canTakeCall(Call call);

    void takeCall(Call call) {

    }

    abstract void move();

    int getCurrentFloor() {

        return currentFloor;
    }

    String getDirection() {

        return "";
    }
}
