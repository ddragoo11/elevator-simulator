package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.mockito.Mockito.*;

public class ComplexSchedulerTest {

    @Test
    public void assignCallToClosest() {
        ComplexScheduler scheduler = new ComplexScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator1 = mock(Elevator.class);
        Elevator elevator2 = mock(Elevator.class);
        Call call = new Call(5, 11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        when(elevator1.canTakeCall(call)).thenReturn(true);
        when(elevator2.canTakeCall(call)).thenReturn(true);
        when(elevator1.getCurrentFloor()).thenReturn(1);
        when(elevator2.getCurrentFloor()).thenReturn(11);
        elevators.add(elevator1);
        elevators.add(elevator2);
        scheduler.assignCall(elevators);
        verify(elevator1).takeCall(call);
        verify(elevator2, never()).takeCall(call);
    }

    @Test
    public void noElevatorCanTakeCall() {
        ComplexScheduler scheduler = new ComplexScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator = mock(Elevator.class);
        Call call = new Call(1, 11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        when(elevator.canTakeCall(call)).thenReturn(false);
        elevators.add(elevator);
        scheduler.assignCall(elevators);
        verify(elevator, never()).takeCall(call);
    }

    @Test
    public void noElevatorInBuilding() {
        ComplexScheduler scheduler = new ComplexScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Call call = new Call(1, 11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        scheduler.assignCall(elevators);
    }

    @Test
    public void twoElevatorsEqualDistanceFromCall() {
        ComplexScheduler scheduler = new ComplexScheduler();
        ArrayList<Elevator> elevators = new ArrayList<>();
        Elevator elevator1 = mock(Elevator.class);
        Elevator elevator2 = mock(Elevator.class);
        Call call = new Call(5, 11);
        scheduler.loadCalls(new ArrayList<>(Arrays.asList(call)));
        when(elevator1.canTakeCall(call)).thenReturn(true);
        when(elevator2.canTakeCall(call)).thenReturn(true);
        when(elevator1.getCurrentFloor()).thenReturn(1);
        when(elevator2.getCurrentFloor()).thenReturn(9);
        elevators.add(elevator1);
        elevators.add(elevator2);
        scheduler.assignCall(elevators);
        verify(elevator1).takeCall(call);
        verify(elevator2, never()).takeCall(call);
    }
}
