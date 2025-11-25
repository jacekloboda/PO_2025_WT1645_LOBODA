package agh.ics.oop.model;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.util.MapVisualizer;


public class RectangularMap extends AbstractWorldMap {
     private static final Vector2d lowerLeft = new Vector2d(0, 0);
     private final Vector2d upperRight;


     public RectangularMap(int width, int height) {
         this.upperRight = new Vector2d(width-1, height-1);
     }

     public boolean canMoveTo(Vector2d position) {
         return super.canMoveTo(position)
                 && position.follows(lowerLeft)
                 && position.precedes(upperRight);
     }

     public String toString() {
         MapVisualizer mapVisualizer = new MapVisualizer(this);
         return mapVisualizer.draw(lowerLeft, upperRight);
     }
}
