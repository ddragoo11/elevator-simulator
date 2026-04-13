package edu.sandiego.comp305;
import org.junit.jupiter.api.*;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class FreightElevatorTest {

    @Mock
    Call mockCall = mock(Call.class);
    Call mockCall2 = mock(Call.class);
    FreightElevator fe = new FreightElevator();

    //Tests for canTakeCall
    @Test
    public void TestCanTakeCallIdle() {
        when(mockCall.getStartFloor()).thenReturn(2);
        when(mockCall.getEndFloor()).thenReturn(5);

        assertTrue(fe.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeSecondCallUp() {
        // existing: 7 -> 12, new: 4 -> 6
        fe.direction = "up";
        fe.currentFloor = 3;
        fe.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(7);
        when(mockCall.getEndFloor()).thenReturn(12);
        when(mockCall2.getStartFloor()).thenReturn(4);
        when(mockCall2.getEndFloor()).thenReturn(6);

        assertTrue(fe.canTakeCall(mockCall2));
    }
    @Test
    void TestCanTakeSecondCallFalse() {
        // existing: 7 -> 12, new: 4 -> 8 (spec example - should fail)
        fe.direction = "up";
        fe.currentFloor = 3;
        fe.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(7);
        when(mockCall.getEndFloor()).thenReturn(12);
        when(mockCall2.getStartFloor()).thenReturn(4);
        when(mockCall2.getEndFloor()).thenReturn(8);

        assertFalse(fe.canTakeCall(mockCall2));
    }
    @Test
    void TestCanTakeSecondCallUpFalse() {
        // existing: 7 -> 12, new: 4 -> 2
        fe.direction = "up";
        fe.currentFloor = 3;
        fe.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(7);
        when(mockCall.getEndFloor()).thenReturn(12);
        when(mockCall2.getStartFloor()).thenReturn(4);
        when(mockCall2.getEndFloor()).thenReturn(2);

        assertFalse(fe.canTakeCall(mockCall2));
    }
    @Test
    void TestCanTakeSecondCallAfter() {
        // new call is completely after existing — no overlap
        fe.direction = "up";
        fe.currentFloor = 3;
        fe.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(4);
        when(mockCall.getEndFloor()).thenReturn(7);
        when(mockCall2.getStartFloor()).thenReturn(8);
        when(mockCall2.getEndFloor()).thenReturn(11);

        assertTrue(fe.canTakeCall(mockCall2));
    }
    @Test
    void TestCanTakeCallChangeDir() {
        //if headed back to ground floor can change direction to answer
        fe.currentFloor = 5;
        fe.direction = "down";
        when(mockCall.getStartFloor()).thenReturn(7);
        when(mockCall.getEndFloor()).thenReturn(10);

        assertTrue(fe.canTakeCall(mockCall));
    }
}
