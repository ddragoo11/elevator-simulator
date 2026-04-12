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
    public boolean canTakeCall(Call call) {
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
        if (this.assignedCalls.isEmpty()) return "idle";
        int diff = call.getEndFloor() - call.getStartFloor();
        String dir = (diff > 0) ? "up" : "down";
        return dir;
    }

    //should this be in elevator?
    public void move() {
        //move to ground floor if empty & no calls
        //advances every cycle
        //if (this.currentFloor > 0 && this.currentFloor != call.getEndFloor()) {
            if (this.direction == "idle") {
                return; //this logic should really happen in takecall
            }
            if (this.direction == "up") {
                this.currentFloor++;
            }
            if (this.direction == "down") {
                this.currentFloor--;
            }
//        }
//        this.direction = "idle";
        //or do call's move?
    }

    //should this be in elevator?
    public void takeCall(Call call) {
        return;
    }
    //should this be in elevator
    @Override
    public int getCurrentFloor() {
        return currentFloor;
    }
}
