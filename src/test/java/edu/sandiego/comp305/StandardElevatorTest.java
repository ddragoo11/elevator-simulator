package edu.sandiego.comp305;
import org.junit.jupiter.api.*;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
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

    @Test
    public void testCanTakeCallTrue() {
        se.direction = "up";
//        mockCall.getStartFloor() = 2;
//        mockCall.getEndFloor() = 5;
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.push(mockCall);

        assertTrue(se.canTakeCall(mockCall));
    }
    @Test
    public void testCanTakeCallFalse() {
        se.direction = "down";
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);
        se.assignedCalls.push(mockCall);
        assertFalse(se.canTakeCall(mockCall));
    }
}
