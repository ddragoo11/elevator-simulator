package edu.sandiego.comp305;
import org.junit.jupiter.api.*;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class StandardElevatorTest {
    @Mock
    Call mockCall = mock(Call.class);
    StandardElevator se = new StandardElevator();

    //Tests for canTakeCall
    @Test
    public void testCanTakeCallIdleTrue() {
        //this should never be false because it can
        when(mockCall.getStartFloor()).thenReturn(5);
        when(mockCall.getEndFloor()).thenReturn(3);
        assertTrue(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallUpTrue() {
        se.direction = "up";
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.add(mockCall);

        assertTrue(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallUpFalse() {
        se.direction = "up";
        se.currentFloor = 3;
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.add(mockCall);
        assertFalse(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallDownTrue() {
        se.direction = "down";
        se.currentFloor = 7;
        when(mockCall.getStartFloor()).thenReturn(5);
        when(mockCall.getEndFloor()).thenReturn(2);
        se.assignedCalls.add(mockCall);
        assertTrue(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallDownFalse() {
        se.direction = "down";
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.add(mockCall);
        assertFalse(se.canTakeCall(mockCall));
    }

    //Tests for getDirection
    @Test
    public void TestDirectionDown() {
        when(mockCall.getStartFloor()).thenReturn(5);
        when(mockCall.getEndFloor()).thenReturn(2);
        se.assignedCalls.add(mockCall);
        assertEquals("down",se.checkDirection(mockCall));
    }

    @Test
    public void TestDirectionUp() {
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.add(mockCall);
        assertEquals("up", se.checkDirection(mockCall));
    }

    //Tests for takeCall
    @Test
    public void TestTakeCall() {
        se.direction = "up";
        se.takeCall(mockCall);
        assertEquals(1, se.assignedCalls.size());
    }
    @Test
    public void TestTakeCallIdle() {
        se.direction = "idle";
        when(mockCall.getStartFloor()).thenReturn(5);
        when(mockCall.getEndFloor()).thenReturn(2);
        se.takeCall(mockCall);
        assertEquals("down", se.direction);

    }


    //Tests for move
    @Test
    public void TestMoveIdle() {
        se.direction = "idle";
        se.currentFloor = 1;
        se.move();
        assertEquals(1,se.getCurrentFloor());

    }
    @Test
    public void TestMoveUp() {
        se.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(4);
        when(mockCall.getEndFloor()).thenReturn(6);
        se.direction = "up";
        se.currentFloor = 1;
        se.move();
        assertEquals(2,se.getCurrentFloor());

    }
    @Test
    public void TestMoveUpStop() {
        when(mockCall.getStartFloor()).thenReturn(4);
        when(mockCall.getEndFloor()).thenReturn(6);
        se.assignedCalls.add(mockCall);
        se.direction = "up";
        se.currentFloor = 4;
        se.move();
        assertEquals(4, se.currentFloor);

    }
    @Test
    public void TestMoveDown() {
        se.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(4);
        when(mockCall.getEndFloor()).thenReturn(2);
        se.direction = "down";
        se.currentFloor = 6;
        se.move();
        assertEquals(5,se.getCurrentFloor());
    }
}
