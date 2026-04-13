package edu.sandiego.comp305;

import java.util.ArrayList;
import java.util.Stack;

public abstract class Elevator {

    public int currentFloor;
    public int targetFloor;
    public String direction;
    public int occupancy;
    public ArrayList<Call> assignedCalls;
    public boolean isEmpty;

    public Elevator() {
        this.currentFloor = 1;
        this.targetFloor = 1;
        this.direction = "idle";
        this.occupancy = 0;
        this.isEmpty = false;
        this.assignedCalls = new ArrayList<Call>();
    }
    abstract boolean canTakeCall(Call call);

    void takeCall(Call call) {
        if(canTakeCall(call)) move();
    }

    abstract void move();

    public int getCurrentFloor() {

        return currentFloor;
    }

    String getDirection() {

        return "";
    }
}
