package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SimpleSchedulerTest {

    @Test
    public void assignCallToLeftFirst() {
        SimpleScheduler scheduler = new SimpleScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator = mock(Elevator.class);
        Call call = new Call(1,11);
        when(elevator.canTakeCall(call)).thenReturn(true);
        elevators.add(elevator);
        scheduler.assignCall(elevators, call);
        verify(elevator).takeCall(call);
    }

    @Test
    public void noElevatorsAvailable() {
        SimpleScheduler scheduler = new SimpleScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator = mock(Elevator.class);
        Call call = new Call(1,11);
        when(elevator.canTakeCall(call)).thenReturn(false);
        elevators.add(elevator);
        scheduler.assignCall(elevators, call);
        verify(elevator, never()).takeCall(call);
    }
}
