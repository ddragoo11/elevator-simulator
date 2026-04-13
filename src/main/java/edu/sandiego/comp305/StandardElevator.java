package edu.sandiego.comp305;

import java.lang.reflect.Array;
import java.util.*;

public class StandardElevator extends Elevator {

    public StandardElevator() {
        this.currentFloor = 1;
        this.targetFloor = 1;
        this.direction = "idle";
        this.occupancy = 0;
        this.isEmpty = false;
        this.assignedCalls = new ArrayList<Call>();
    }
    public boolean canTakeCall(Call call) {
        String dir = checkDirection(call);
        switch(dir) {
            case "idle":
                //accept becuase on ground floor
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
        if (assignedCalls.isEmpty()) {
            if (this.currentFloor > 1) {
                this.direction = "down";
                this.currentFloor--;
                return;
            } else {
                this.direction = "idle"; // sitting idle on ground floor
            }
            return;
        }

        this.targetFloor = findNextTargetFloor();

        if (this.currentFloor == this.targetFloor) {
            // check for drop off first
            Iterator<Call> iterator = this.assignedCalls.iterator();
            while (iterator.hasNext()) {
                Call call = iterator.next();
                if (call.getEndFloor() == this.currentFloor) {
                    iterator.remove();
                    this.occupancy--;
                    return; // sit idle this round
                }
            }
            // check for pickup
            for (Call call : assignedCalls) {
                if (call.getStartFloor() == this.currentFloor) {
                    this.occupancy++;
                    return; // sit idle this round
                }
            }
            return;
        }

        // otherwise move one floor toward target
        if (this.currentFloor < this.targetFloor) {
            this.direction = "up";
            this.currentFloor++;
        } else {
            this.direction = "down";
            this.currentFloor--;
        }
    }

    private int findNextTargetFloor() {
        ArrayList<Integer> targets = new ArrayList<>();

        for (Call call : assignedCalls) {
            if (this.direction.equals("up")) {
                if (call.getStartFloor() >= this.currentFloor) targets.add(call.getStartFloor());
                if (call.getEndFloor() >= this.currentFloor) targets.add(call.getEndFloor());
            } else if (this.direction.equals("down")) {
                if (call.getStartFloor() <= this.currentFloor) targets.add(call.getStartFloor());
                if (call.getEndFloor() <= this.currentFloor) targets.add(call.getEndFloor());
            }
        }
        if (this.direction.equals("up")) return Collections.min(targets);
        else if (this.direction.equals("down")) return Collections.max(targets);
        return 1; // return 1 when idle
    }

    public void takeCall(Call call) {
        this.assignedCalls.add(call);
        // set direction on first call from groud floor idle
        if (this.direction.equals("idle")) {
            this.direction = call.getEndFloor() > call.getStartFloor() ? "up" : "down";
        }
    }
}
