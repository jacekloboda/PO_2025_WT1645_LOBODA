package agh.ics.oop.model;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.util.MapVisualizer;


public class RectangularMap extends AbstractWorldMap {
     private final Boundary boundary;


     public RectangularMap(int width, int height) {
         this.boundary = new Boundary(new Vector2d(0, 0), new Vector2d(width-1, height-1));
     }

     public boolean canMoveTo(Vector2d position) {
         return super.canMoveTo(position)
                 && position.follows(getCurrentBounds().lowerLeft())
                 && position.precedes(getCurrentBounds().upperRight());
     }

     public Boundary getCurrentBounds() {
         return boundary;
     }
}
