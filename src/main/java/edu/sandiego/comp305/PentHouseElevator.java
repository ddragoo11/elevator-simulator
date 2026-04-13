package edu.sandiego.comp305;

import java.util.*;

public class PentHouseElevator extends Elevator {

    private int topFloor;

    public PentHouseElevator(int topFloor) {
        this.currentFloor = 1;
        this.direction = "idle";
        this.occupancy = 0;
        this.assignedCalls = new ArrayList<Call>();
        this.topFloor = topFloor;
    }

    @Override
    public boolean canTakeCall(Call call) {
        //can only travel between ground floor and top floor
        boolean validFloors = (call.getStartFloor() == 1 || call.getStartFloor() == topFloor)
                && (call.getEndFloor() == 1 || call.getEndFloor() == topFloor);
        if (!validFloors) return false;

        //can change drection to answer call if empty
        if (this.occupancy == 0 && this.assignedCalls.isEmpty()) return true;

        // if occupied, call must match current direction
        String dir = checkDirection(call);
        return this.direction.equals(dir);
    }
    public String checkDirection(Call call) {
        if (this.assignedCalls.isEmpty()) return "idle";
        int diff = call.getEndFloor() - call.getStartFloor();
        String dir = (diff > 0) ? "up" : "down";
        return dir;
    }

    @Override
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
                iterator.remove();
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

    @Override
    public void takeCall(Call call) {
        this.assignedCalls.add(call);
        if (this.direction.equals("idle")) {
            this.direction = call.getEndFloor() > call.getStartFloor() ? "up" : "down";
        }
    }

    @Override
    public int getCurrentFloor() {
        return currentFloor;
    }
}