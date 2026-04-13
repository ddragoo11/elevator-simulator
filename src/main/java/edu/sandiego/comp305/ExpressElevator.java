package edu.sandiego.comp305;

import java.util.*;

public class ExpressElevator extends Elevator {

    private int topFloor;
    private int midFloor;

    public ExpressElevator(int topFloor) {
        this.currentFloor = 1;
        this.direction = "idle";
        this.occupancy = 0;
        this.assignedCalls = new ArrayList<Call>();
        this.topFloor = topFloor;
        this.midFloor = topFloor / 2 + 1; // first floor of top half
    }

    @Override
    public boolean canTakeCall(Call call) {
        //only services top half of building and ground floor
        boolean validStart = call.getStartFloor() == 1 || call.getStartFloor() >= midFloor;
        boolean validEnd = call.getEndFloor() == 1 || call.getEndFloor() >= midFloor;
        if (!validStart || !validEnd) return false;

        //accept valid call if empty
        if (this.occupancy == 0 && this.assignedCalls.isEmpty()) return true;

        //take other calls if also on same direction (and valid floors)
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
        if (assignedCalls.isEmpty()) {
            if (this.currentFloor > 1) {
                this.direction = "down";
                this.currentFloor--;
            } else {
                this.direction = "idle";
            }
            return;
        }

        this.targetFloor = findNextTargetFloor();

        if (this.currentFloor == this.targetFloor) {
            Iterator<Call> iterator = this.assignedCalls.iterator();
            while (iterator.hasNext()) {
                Call call = iterator.next();
                if (call.getEndFloor() == this.currentFloor) {
                    iterator.remove();
                    this.occupancy--;
                    return;
                }
            }
            for (Call call : assignedCalls) {
                if (call.getStartFloor() == this.currentFloor) {
                    this.occupancy++;
                    return;
                }
            }
            return;
        }

        if (this.currentFloor < this.targetFloor) {
            this.direction = "up";
            this.currentFloor++;
        } else {
            this.direction = "down";
            this.currentFloor--;
        }
    }

    int findNextTargetFloor() {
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
        return 1;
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