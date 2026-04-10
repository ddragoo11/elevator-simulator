package edu.sandiego.comp305;

import java.util.ArrayList;

public class Building {

    int numFloors;
    ArrayList<Elevator> elevatorList;

    public Building(int numFloors){
        this.numFloors = numFloors;
        this.elevatorList = new ArrayList<Elevator>();
    }

    public void addElevator(Elevator elevator){
        elevatorList.add(elevator);
    }

    public ArrayList<Elevator> getElevatorList(){
        return elevatorList;
    }

    public int getNumFloors(){
        return numFloors;
    }
}
