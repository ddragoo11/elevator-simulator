package edu.sandiego.comp305;

public class Call {

    private int startFloor;
    private int endFloor;
    private boolean pickedUp = false;

    public Call(int startFloor, int endFloor) {
        this.startFloor = startFloor;
        this.endFloor = endFloor;
    }

    public int getStartFloor() {
        return startFloor;
    }

    public int getEndFloor() {
        return endFloor;
    }

    public boolean isPickedUp() {
        return pickedUp;
    }

    public void setPickedUp(boolean pickedUp) {
        this.pickedUp = pickedUp;
    }

    public String getDirection() {
        if (this.endFloor > this.startFloor) return "up";
        else return "down";

    }
}
