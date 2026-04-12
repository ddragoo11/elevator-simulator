package edu.sandiego.comp305;
import org.junit.jupiter.api.*;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class StandardElevatorTest {
    //see comp305-hw07-testing
//    @Test
//    public void testGetResponseTrue() {
//        //when isPalindrome is true should return "Yes"
//        String response = Palindrome.getResponse(true);
//        assertEquals("Yes", response);
//    }
//    this.currentFloor = 1;
//        this.direction = "idle";
//        this.occupancy = 0;
//        this.isEmpty = false;
//        this.assignedCalls = new ArrayList<Call>();

//    Call mockCall = mock(Call.class);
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
        se.assignedCalls.push(mockCall);

        assertTrue(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallUpFalse() {
        se.direction = "up";
        se.currentFloor = 3;
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.push(mockCall);
        assertFalse(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallDownTrue() {
        se.direction = "down";
        se.currentFloor = 7;
        when(mockCall.getStartFloor()).thenReturn(5);
        when(mockCall.getEndFloor()).thenReturn(2);
        se.assignedCalls.push(mockCall);
        assertFalse(se.canTakeCall(mockCall));
    }

    @Test
    public void testCanTakeCallDownFalse() {
        se.direction = "down";
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.push(mockCall);
        assertFalse(se.canTakeCall(mockCall));
    }

    //Tests for getDirection
    @Test
    public void TestDirectionDown() {
        when(mockCall.getStartFloor()).thenReturn(5);
        when(mockCall.getEndFloor()).thenReturn(2);
        se.assignedCalls.push(mockCall);
        assertEquals("down",se.checkDirection(mockCall));
    }

    @Test
    public void TestDirectionUp() {
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.push(mockCall);
        assertEquals("up", se.checkDirection(mockCall));
    }

    //Tests for takeCall
    @Test
    public void TestTakeCallIdle() {
        when(se.getCurrentFloor()).thenReturn(2);
    }

    //Tests for move
    @Test
    public void TestMoveIdle() {
        se.direction = "idle";
        se.currentFloor = 1;
//        when(mockCall.getStartFloor()).thenReturn(2);
//        when(mockCall.getEndFloor()).thenReturn(5);
        se.move();
        assertEquals(1,se.getCurrentFloor());

    }
    @Test
    public void TestMoveUp() {
        se.direction = "up";
        se.currentFloor = 1;
        se.move();
        assertEquals(2,se.getCurrentFloor());

    }
    @Test
    public void TestMoveDown() {
        se.direction = "down";
        se.currentFloor = 2;
        se.move();
        assertEquals(1,se.getCurrentFloor());

    }
//    @Test
//    public void TestMoveZero() {
//        se.direction = "down";
//        se.currentFloor = 1;
//        se.move();
//        assertEquals(1,se.getCurrentFloor());
//
//    }

    //Tests for getCurrentFloor
}
