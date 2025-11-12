package agh.ics.oop.model;

import java.lang.Math;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

public class GrassField implements WorldMap{

    private final int grassCount;
    private static final Vector2d lowerLeft = new Vector2d(0, 0);
    private final Vector2d upperRight;
    private final Map<Vector2d, Animal> animals = new HashMap();
    private final Map<Vector2d, Grass> grass = new HashMap();

    public GrassField(int grassCount) {
        this.grassCount = grassCount;
        this.upperRight = new Vector2d((int)Math.sqrt(10*grassCount), (int)Math.sqrt(10*grassCount));
        generateGrass();
    }

    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }

    public boolean place(Animal animal) {
        return false;
    }

    public void move(Animal animal, MoveDirection direction) {
        return;
    }

    public WorldElement objectAt(Vector2d position) {
        if(animals.containsKey(position)) {
            return animals.get(position);
        }
        if(grass.containsKey(position)) {
            return grass.get(position);
        }
        return null;
    }

    public boolean canMoveTo(Vector2d position) {
        return !isOccupied(position);
    }

    private void generateGrass() {
        int i = 0;
        while(i < grassCount) {
            int grassRange = (int) Math.sqrt(10*grassCount);
            Vector2d position = new Vector2d((int)(Math.random()*grassRange), (int)(Math.random()*grassRange));
            if(!isOccupied(position)) {
                Grass newGrass = new Grass(position);
                grass.put(position, newGrass);
                i++;
            }
        }
        return;
    }
}
