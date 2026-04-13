package edu.sandiego.comp305;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExpressElevatorTest {

    private static final int TOP_FLOOR = 20;
    private static final int MID_FLOOR = 11; // 20/2 + 1

    @Mock
    Call mockCall = mock(Call.class);
    Call mockCall2 = mock(Call.class);
    ExpressElevator ee = new ExpressElevator(TOP_FLOOR);


    @Test
    void TestCanTakeCallIdle() {
        ee.currentFloor = 1;
        ee.direction = "idle";
        when(mockCall.getStartFloor()).thenReturn(1);
        when(mockCall.getEndFloor()).thenReturn(15);

        assertTrue(ee.canTakeCall(mockCall));
    }
    @Test
    void TestCanTakeCallDown() {
        when(mockCall.getStartFloor()).thenReturn(15);
        when(mockCall.getEndFloor()).thenReturn(1);

        assertTrue(ee.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeCallBetween() {
        when(mockCall.getStartFloor()).thenReturn(18);
        when(mockCall.getEndFloor()).thenReturn(12);

        assertTrue(ee.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeCallDownFalse() {
        when(mockCall.getStartFloor()).thenReturn(8);
        when(mockCall.getEndFloor()).thenReturn(3);

        assertFalse(ee.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeCallBetweenFalse() {
        when(mockCall.getStartFloor()).thenReturn(18); // bottom half, not ground
        when(mockCall.getEndFloor()).thenReturn(9);

        assertFalse(ee.canTakeCall(mockCall));
    }

    @Test
    void TestCanTakeCallMiddle() {
        // midFloor is first valid floor of top half
        when(mockCall.getStartFloor()).thenReturn(MID_FLOOR);
        when(mockCall.getEndFloor()).thenReturn(TOP_FLOOR);

        assertTrue(ee.canTakeCall(mockCall));
    }


    @Test
    void TestCanTakeCallChangeDir() {
        //can change direction if empty (no calls)
        ee.direction = "down";
        ee.currentFloor = 17;
        when(mockCall.getStartFloor()).thenReturn(TOP_FLOOR);
        when(mockCall.getEndFloor()).thenReturn(1);

        assertTrue(ee.canTakeCall(mockCall));
    }



    // --- occupied elevator cases ---

    @Test
    void TestCanTakeSecondCallTrue() {
        ee.direction = "up";
        ee.currentFloor = 5;
        ee.occupancy = 1;
        ee.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(1);
        when(mockCall.getEndFloor()).thenReturn(15);
        when(mockCall2.getStartFloor()).thenReturn(11);
        when(mockCall2.getEndFloor()).thenReturn(18);

        assertTrue(ee.canTakeCall(mockCall2));
    }

    @Test
    void TestCanTakeSecondCallFalse() {
        ee.direction = "up";
        ee.currentFloor = 5;
        ee.occupancy = 1;
        ee.assignedCalls.add(mockCall);
        when(mockCall.getStartFloor()).thenReturn(1);
        when(mockCall.getEndFloor()).thenReturn(15);
        when(mockCall2.getStartFloor()).thenReturn(18);
        when(mockCall2.getEndFloor()).thenReturn(1); // goes down

        assertFalse(ee.canTakeCall(mockCall2));
    }
}