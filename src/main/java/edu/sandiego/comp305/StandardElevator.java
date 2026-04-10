package edu.sandiego.comp305;

import java.util.ArrayList;
import java.util.Stack;

public class StandardElevator extends Elevator {

    public StandardElevator() {
        this.currentFloor = 1;
        this.direction = "idle";
        this.occupancy = 0;
        this.isEmpty = false;
        this.assignedCalls = new Stack<Call>();
    }
    boolean canTakeCall(Call call) {
        String dir = checkDirection(call);
//        if (this.direction != dir) return false; //false if call is in opposite direction
        switch(dir) {
            case "idle":
                return true;
            case "up": //accept if call's floor is on the way up
                if (dir.equals(this.direction) && this.currentFloor <= call.getStartFloor()) {
                    return true;
                }
                break;
            case "down": //accept if call's floor is on the way down
                if (dir.equals(this.direction) && this.currentFloor >= call.getStartFloor()) {
                    return true;
                }
                break;
        }
        return false;
    }

    public String checkDirection(Call call) {
        if (this.assignedCalls.isEmpty()) return "idle"; // need this!
        int diff = call.getEndFloor() - call.getStartFloor();
        String dir = (diff > 0) ? "up" : "down";
        return dir;
    }
    void move() {

    }
}
