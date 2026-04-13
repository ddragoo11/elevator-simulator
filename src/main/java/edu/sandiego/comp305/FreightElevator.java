package edu.sandiego.comp305;

import java.util.*;

public class FreightElevator extends Elevator {

    public FreightElevator() {
        this.currentFloor = 1;
        this.targetFloor = 1;
        this.direction = "idle";
        this.occupancy = 0;
        this.assignedCalls = new ArrayList<Call>();
    }
    boolean canTakeCall(Call call) {
        //change direction to answer if going back to ground floor
        if (this.occupancy == 0 && this.assignedCalls.isEmpty()) {
            return true;
        }

        //compare directions
        String dir = checkDirection(call);
        //must match current direction
        if (!this.direction.equals(dir)) return false;

        //new call's pickup must be after current floor
        if (this.direction.equals("up") && call.getStartFloor() < this.currentFloor) return false;
        if (this.direction.equals("down") && call.getStartFloor() > this.currentFloor) return false;

        //cant hae more than 1 person at a time
        for (Call existing : assignedCalls) {
            int existingMin = Math.min(existing.getStartFloor(), existing.getEndFloor());
            int existingMax = Math.max(existing.getStartFloor(), existing.getEndFloor());
            int newMin = Math.min(call.getStartFloor(), call.getEndFloor());
            int newMax = Math.max(call.getStartFloor(), call.getEndFloor());

            boolean overlaps = newMin <= existingMax && newMax >= existingMin;
            if (overlaps) return false;
        }

        return true;
    }
    public String checkDirection(Call call) {
        if (this.assignedCalls.isEmpty()) return "idle";
        int diff = call.getEndFloor() - call.getStartFloor();
        String dir = (diff > 0) ? "up" : "down";
        return dir;
    }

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
            handleStop();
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

    public void handleStop() {
        //check for dropoffs first
        Iterator<Call> iterator = this.assignedCalls.iterator();
        while (iterator.hasNext()) {
            Call call = iterator.next();
            if (call.getEndFloor() == this.currentFloor) {
                iterator.remove(); //remove Call
                this.occupancy--;
                return; // sit idle this round
            }
        }
        //check for pickups
        for (Call call : assignedCalls) {
            if (call.getStartFloor() == this.currentFloor) {
                this.occupancy++;
                return; // sit idle this round
            }
        }
    }

    public void takeCall(Call call) {
        this.assignedCalls.add(call);
        // set direction on first call from groud floor idle
        if (this.direction.equals("idle")) {
            this.direction = call.getEndFloor() > call.getStartFloor() ? "up" : "down";
        }
    }
}