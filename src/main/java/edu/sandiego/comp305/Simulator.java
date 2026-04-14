package edu.sandiego.comp305;

import java.io.*;
import java.util.*;

public class Simulator {

    private int numFloors;
    private Scheduler scheduler;
    private ArrayList<Elevator> elevators;

    public Simulator(int numFloors, Scheduler scheduler, ArrayList<Elevator> elevators) {
        this.numFloors = numFloors;
        this.scheduler = scheduler;
        this.elevators = elevators;
    }

    private boolean done() {
        // keep running until all calls assigned & all elevators back on floor 1
        if (!scheduler.getUnassignedCalls().isEmpty()) return false;
        for (Elevator elevator : elevators) {
            if (!elevator.assignedCalls.isEmpty()) return false;
            if (elevator.currentFloor != 1) return false;
        }
        return true;
    }

    public void run() {

        // validate all calls can be serviced before starting
        ArrayList<Call> unserviceableCalls = findUnserviceableCalls();
        if (!unserviceableCalls.isEmpty()) {
            printUnserviceableMessage(unserviceableCalls);
            return;
        }
        int round = 1;

        while (!done()) {

            printRoundHeader(round);

            //run scheduler to assign calls
            scheduler.assignCall(elevators);


            //move elevators accordingly
            for (Elevator elevator : elevators) {
                elevator.move();
            }

            printRoundState();
            round++;
        }
    }

    private ArrayList<Call> findUnserviceableCalls() {
        ArrayList<Call> unserviceable = new ArrayList<>();
        for (Call call : scheduler.getUnassignedCalls()) {
            boolean anyCanTake = false;
            for (Elevator elevator : elevators) {
                if (elevator.canTakeCall(call)) {
                    anyCanTake = true;
                    break;
                }
            }
            if (!anyCanTake) unserviceable.add(call);
        }
        return unserviceable;
    }

    private void printUnserviceableMessage(ArrayList<Call> unserviceableCalls) {
        System.err.println("Error: The following calls cannot be serviced by any elevator:");
        for (Call call : unserviceableCalls) {
            System.err.print("  (" + call.getStartFloor() + ", " + call.getEndFloor() + ")");
        }
        System.err.println("\nPlease add appropriate elevators or adjust number of floors");
    }

    private void printRoundHeader(int round) {
        System.out.println("==============================================");
        System.out.println("Round " + round);
        System.out.println("==============================================");
    }

    private void printRoundState() {
        for (Elevator elevator : elevators) {
            System.out.println(getElevatorTypeName(elevator) + "\t"
                    + elevator.currentFloor + " "
                    + elevator.direction + " "
                    + formatCalls(elevator.assignedCalls) + "\t"
                    + elevator.occupancy);
        }
        System.out.println("Unassigned calls: " + formatCalls(scheduler.getUnassignedCalls()));
        System.out.println();
    }

    private String getElevatorTypeName(Elevator elevator) {
        if (elevator instanceof StandardElevator) return "Standard";
        if (elevator instanceof FreightElevator) return "Freight";
        if (elevator instanceof PentHouseElevator) return "PentHouse";
        if (elevator instanceof ExpressElevator) return "Express";
        return "Unknown";
    }

    private String formatCalls(ArrayList<Call> calls) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < calls.size(); i++) {
            Call call = calls.get(i);
            sb.append("(").append(call.getStartFloor()).append(", ")
                    .append(call.getEndFloor()).append(")");
            if (i < calls.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static ArrayList<Call> loadCallsFromFile(String filename, int numFloors) {
        ArrayList<Call> calls = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            br.readLine(); //read file headers
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                int start = Integer.parseInt(parts[0].trim());
                int end = Integer.parseInt(parts[1].trim());
                if (start <= numFloors && end <= numFloors) {
                    calls.add(new Call(start, end));
                }

            }
        } catch (IOException e) {
            System.err.println("Error reading calls file: " + e.getMessage());
        }
        return calls;
    }

    public static void main(String[] args) {
        if (args.length != 7) {
            System.err.println("Usage: Simulator <floors> <-s|-c> <standard> <freight> <penthouse> <express> <file>");
            return;
        }

        int numFloors        = Integer.parseInt(args[0]);
        String schedulerType = args[1];
        int numStandard      = Integer.parseInt(args[2]);
        int numFreight       = Integer.parseInt(args[3]);
        int numPentHouse     = Integer.parseInt(args[4]);
        int numExpress       = Integer.parseInt(args[5]);
        String fileName      = args[6];


        //build elevator list in specified order: standard, freight, penthouse, express
        ArrayList<Elevator> elevators = new ArrayList<>();
        for (int i = 0; i < numStandard;  i++) elevators.add(new StandardElevator());
        for (int i = 0; i < numFreight;   i++) elevators.add(new FreightElevator());
        for (int i = 0; i < numPentHouse; i++) elevators.add(new PentHouseElevator(numFloors));
        for (int i = 0; i < numExpress;   i++) elevators.add(new ExpressElevator(numFloors));

        //build scheduler
        Scheduler scheduler = schedulerType.equals("-c") ? new ComplexScheduler() : new SimpleScheduler();

        //load calls and give them to scheduler
        ArrayList<Call> calls = loadCallsFromFile(fileName, numFloors);
        scheduler.loadCalls(calls);

        // run simulation
        Simulator sim = new Simulator(numFloors, scheduler, elevators);
        sim.run();
    }
}