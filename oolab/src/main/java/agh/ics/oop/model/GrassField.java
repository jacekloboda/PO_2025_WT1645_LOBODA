package agh.ics.oop.model;

import agh.ics.oop.model.util.MapVisualizer;

import java.lang.Math;
import java.util.*;

public class GrassField extends AbstractWorldMap{
    private final int grassCount;
    private final Map<Vector2d, Grass> grass = new HashMap();

    public GrassField(int grassCount) {
        this.grassCount = grassCount;
        generateGrass();
    }

    public WorldElement objectAt(Vector2d position) {
        if(super.objectAt(position) != null) {
            return super.objectAt(position);
        }
        return grass.get(position);
    }

    public List<WorldElement> getElements() {
        List<WorldElement> elements = super.getElements();
        elements.addAll(grass.values());
        return elements;
    }

    public boolean isOccupied(Vector2d position) {
        return super.isOccupied(position);
    }

    public String toString() {
        List<WorldElement> elements = this.getElements();
        Vector2d lowerLeft = elements.get(0).getPosition();
        Vector2d upperRight = elements.get(0).getPosition();

        for(WorldElement element : elements) {
            lowerLeft = lowerLeft.lowerLeft(element.getPosition());
            upperRight = upperRight.upperRight(element.getPosition());
        }

        MapVisualizer mapVisualizer = new MapVisualizer(this);
        return mapVisualizer.draw(lowerLeft, upperRight);
    }

    private void generateGrass() {
        int i = 0;
        while(i < grassCount) {
            int grassRange = (int) Math.sqrt(10*grassCount);
            Vector2d position = new Vector2d((int)(Math.random()*grassRange), (int)(Math.random()*grassRange));
            if(!grass.containsKey(position)) {
                Grass newGrass = new Grass(position);
                grass.put(position, newGrass);
                i++;
            }
        }
        return;
    }
}
