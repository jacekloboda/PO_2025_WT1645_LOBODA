package agh.ics.oop.model;

import agh.ics.oop.model.util.MapVisualizer;

import java.util.*;

public abstract class AbstractWorldMap implements WorldMap {
    protected final Map<Vector2d, Animal> animals = new HashMap();
    protected final MapVisualizer mapVisualizer = new MapVisualizer(this);
    protected final List<MapChangeListener> observers = new ArrayList<>();
    protected final static UUID uuid = UUID.randomUUID();

    public void addObserver(MapChangeListener observer) {
        this.observers.add(observer);
    }

    public void removeObserver(MapChangeListener observer) {
        this.observers.remove(observer);
    }

    private void mapChanged(String message) {
        for(MapChangeListener observer : observers) {
            observer.mapChanged(this, message);
        }
    }

    public void place(Animal animal) throws IncorrectPositionException {
        if(canMoveTo(animal.getPosition())) {
            animals.put(animal.getPosition(), animal);
            mapChanged("new animal was placed at " + animal.getPosition());
            return;
        }
        throw new IncorrectPositionException(animal.getPosition());
    }

    public void move(Animal animal, MoveDirection direction) {
        Vector2d oldPosition = animal.getPosition();
        animal.move(direction, this);

        if (!animal.getPosition().equals(oldPosition)) {
            animals.remove(oldPosition, animal);
            animals.put(animal.getPosition(), animal);
            mapChanged("Animal moved from " + oldPosition + " to " + animal.getPosition());
        }
    }

    public abstract Boundary getCurrentBounds();

    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }

    public WorldElement objectAt(Vector2d position) {
        return animals.get(position);
    }

    public boolean canMoveTo(Vector2d position) {
        return !isOccupied(position);
    }

    public List<WorldElement> getElements() {
        return new ArrayList<WorldElement>(animals.values());
    }

    public String toString() {
        return mapVisualizer.draw(getCurrentBounds().lowerLeft(), getCurrentBounds().upperRight());
    }

    public UUID getID() {
        return uuid;
    }
}
