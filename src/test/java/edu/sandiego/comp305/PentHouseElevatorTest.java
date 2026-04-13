package edu.sandiego.comp305;
import org.junit.jupiter.api.*;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PentHouseElevatorTest {

    private static int TOP_FLOOR =20;
    @Mock
    Call mockCall = mock(Call.class);
    Call mockCall2 = mock(Call.class);
    PentHouseElevator phe = new PentHouseElevator(TOP_FLOOR);

    //valid floors
    @Test
    void TestCanTakeOneCallUp() {
        when(mockCall.getStartFloor()).thenReturn(1);
        when(mockCall.getEndFloor()).thenReturn(TOP_FLOOR);

        assertTrue(phe.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeOneCallDown() {
        when(mockCall.getStartFloor()).thenReturn(TOP_FLOOR);
        when(mockCall.getEndFloor()).thenReturn(1);

        assertTrue(phe.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeNormalCallFalse() {
        when(mockCall.getStartFloor()).thenReturn(5); // not ground or top
        when(mockCall.getEndFloor()).thenReturn(TOP_FLOOR);

        assertFalse(phe.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeCallChangeDir() {
        //change direction of empty
        phe.direction = "down";
        phe.currentFloor = 17;
        when(mockCall.getStartFloor()).thenReturn(TOP_FLOOR);
        when(mockCall.getEndFloor()).thenReturn(1);

        assertTrue(phe.canTakeCall(mockCall));
    }

    //occupied tests
    @Test
    void cannotTakeCallInOppositeDirectionWhenOccupied() {
        phe.direction = "up";
        phe.occupancy = 1;
        phe.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(1);
        when(mockCall.getEndFloor()).thenReturn(TOP_FLOOR);
        when(mockCall2.getStartFloor()).thenReturn(TOP_FLOOR);
        when(mockCall2.getEndFloor()).thenReturn(1); // goes down

        assertFalse(phe.canTakeCall(mockCall2));
    }

    @Test
    void TestCanTakeDuplicateCallTrue() {
        phe.direction = "up";
        phe.occupancy = 1;
        phe.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(1);
        when(mockCall.getEndFloor()).thenReturn(TOP_FLOOR);
        when(mockCall2.getStartFloor()).thenReturn(1);
        when(mockCall2.getEndFloor()).thenReturn(TOP_FLOOR);

        assertTrue(phe.canTakeCall(mockCall2));
    }
}