package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SimpleSchedulerTest {

    @Test
    public void assignCallToLeftFirst() {
        SimpleScheduler scheduler = new SimpleScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator = mock(Elevator.class);
        Call call = new Call(1,11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        when(elevator.canTakeCall(call)).thenReturn(true);
        elevators.add(elevator);
        scheduler.assignCall(elevators);
        verify(elevator).takeCall(call);
    }

    @Test
    public void noElevatorsAvailable() {
        SimpleScheduler scheduler = new SimpleScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator = mock(Elevator.class);
        Call call = new Call(1,11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        when(elevator.canTakeCall(call)).thenReturn(false);
        elevators.add(elevator);
        scheduler.assignCall(elevators);
        verify(elevator, never()).takeCall(call);
    }

    @Test
    public void firstElevatorCantTakeCall() {
        SimpleScheduler scheduler = new SimpleScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator1 = mock(Elevator.class);
        Elevator elevator2 = mock(Elevator.class);
        Call call = new Call(1,11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        when(elevator1.canTakeCall(call)).thenReturn(false);
        when(elevator2.canTakeCall(call)).thenReturn(true);
        elevators.add(elevator1);
        elevators.add(elevator2);
        scheduler.assignCall(elevators);
        verify(elevator1, never()).takeCall(call);
        verify(elevator2).takeCall(call);
    }

    @Test
    public void TestLoadCall() {
        SimpleScheduler scheduler = new SimpleScheduler();
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(new Call(1,11))));

        assertEquals(1, scheduler.getUnassignedCalls().size());
    }
}
