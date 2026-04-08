package edu.sandiego.comp305;

public class Call {

    private int startFloor;
    private int endFloor;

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
}
