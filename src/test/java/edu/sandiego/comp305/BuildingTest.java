package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class BuildingTest {

    @Test
    public void numFloorsTest(){

        Building building = new Building(11);
        assertEquals(11, building.numFloors);
    }

    @Test
    public void addElevatorTest(){
        Building building = new Building(11);
        Elevator elevator = mock(Elevator.class);
        building.addElevator(elevator);
        assertEquals(1, building.elevatorList.size());
    }

    @Test
    public void getElevatorListTest(){
        Building building = new Building(11);
        Elevator elevator = mock(Elevator.class);
        building.addElevator(elevator);
        assertEquals(elevator, building.getElevatorList().get(0));
    }

    @Test
    public void getNumFloorsTest(){
        Building building = new Building(11);
        assertEquals(11, building.getNumFloors());
    }
}
