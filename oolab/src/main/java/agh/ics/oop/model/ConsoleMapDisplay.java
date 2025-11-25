package agh.ics.oop.model;

public class ConsoleMapDisplay implements MapChangeListener {
    private int actionCounter = 1;
    public void mapChanged(WorldMap worldMap, String message) {
        synchronized (System.out) {
            System.out.println("Map: " + worldMap.getID());
            System.out.println("Action counter: " + actionCounter);
            System.out.println(message);
            System.out.println(worldMap.toString());
            actionCounter++;
        }
    }
}