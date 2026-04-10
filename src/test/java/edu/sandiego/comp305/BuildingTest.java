package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuildingTest {

    @Test
    public void numFloorsTest(){

        Building building = new Building(11);
        assertEquals(11, building.numFloors);
    }
}
