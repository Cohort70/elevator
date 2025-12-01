package ait.elevator.task;

import ait.elevator.model.Elevator;

public class Truck1 implements Runnable{
    private static Object monitor = new Object();
    private int nRaces;
    private int capacity;
    private Elevator[] elevators;

    public Truck1(int nRaces, int capacity, Elevator... elevators) {
        this.nRaces = nRaces;
        this.capacity = capacity;
        this.elevators = elevators;
    }

    @Override
    public void run() {
        for (int i = 0; i < nRaces; i++) {
            synchronized (monitor) {
                elevators[0].add(capacity / elevators.length);
                elevators[1].add(capacity / elevators.length);
            }
        }
    }

}
