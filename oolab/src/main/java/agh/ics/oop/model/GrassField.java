package agh.ics.oop.model;

import agh.ics.oop.model.util.MapVisualizer;
import agh.ics.oop.model.util.RandomPositionGenerator;

import java.util.*;

import static java.lang.Math.sqrt;

public class GrassField extends AbstractWorldMap{
    private final int grassCount;
    private final Map<Vector2d, Grass> grasses = new HashMap();

    public GrassField(int grassCount) {
        this.grassCount = grassCount;
        //generateGrass();

        RandomPositionGenerator randomPositionGenerator = new RandomPositionGenerator((int) sqrt(10*grassCount), (int) sqrt(10*grassCount), grassCount);
        for (Vector2d position : randomPositionGenerator) {
            grasses.put(position, new Grass(position));
        }
    }

    public WorldElement objectAt(Vector2d position) {
        if(super.objectAt(position) != null) {
            return super.objectAt(position);
        }
        return grasses.get(position);
    }

    public List<WorldElement> getElements() {
        List<WorldElement> elements = super.getElements();
        elements.addAll(grasses.values());
        return elements;
    }

    public boolean isOccupied(Vector2d position) {
        return super.isOccupied(position);
    }

    public Boundary getCurrentBounds() {
        List<WorldElement> elements = this.getElements();
        if (elements.isEmpty()) {
            return new Boundary(new Vector2d(0 ,0), new Vector2d(0 ,0));
        }

        Vector2d lowerLeft = elements.get(0).getPosition();
        Vector2d upperRight = elements.get(0).getPosition();

        for(WorldElement element : elements) {
            lowerLeft = lowerLeft.lowerLeft(element.getPosition());
            upperRight = upperRight.upperRight(element.getPosition());
        }

        return new Boundary(lowerLeft, upperRight);
    }

    private void generateGrass() {
        int i = 0;
        while(i < grassCount) {
            int grassRange = (int) sqrt(10*grassCount);
            Vector2d position = new Vector2d((int)(Math.random()*grassRange), (int)(Math.random()*grassRange));
            if(!grasses.containsKey(position)) {
                Grass newGrass = new Grass(position);
                grasses.put(position, newGrass);
                i++;
            }
        }
        return;
    }
}
