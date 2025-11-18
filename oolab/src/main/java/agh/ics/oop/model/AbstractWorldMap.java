package agh.ics.oop.model;

import agh.ics.oop.model.util.MapVisualizer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractWorldMap implements WorldMap {
    protected final Map<Vector2d, Animal> animals = new HashMap();
    protected final MapVisualizer mapVisualizer = new MapVisualizer(this);

    public void place(Animal animal) throws IncorrectPositionException {
        if(canMoveTo(animal.getPosition())) {
            animals.put(animal.getPosition(), animal);
            return;
        }
        throw new IncorrectPositionException(animal.getPosition());
    }

    public void move(Animal animal, MoveDirection direction) {
        animals.remove(animal.getPosition(), animal);
        animal.move(direction, this);
        animals.put(animal.getPosition(), animal);
    }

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
}
