package agh.ics.oop.model;

import java.util.HashMap;
import java.util.Map;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.util.MapVisualizer;


public class RectangularMap implements WorldMap {

     private final Map<Vector2d, Animal> animals = new HashMap<>();
     private static final Vector2d lowerLeft = new Vector2d(0, 0);
     private final Vector2d upperRight;


     public RectangularMap(int width, int height) {
         this.upperRight = new Vector2d(width-1, height-1);
     }

     public boolean place(Animal animal) {
         if(canMoveTo(animal.getPosition())) {
             animals.put(animal.getPosition(), animal);
             return true;
         }
         return false;
     }

     public void move(Animal animal, MoveDirection direction) {
         //if(animals.get(animal.getPosition()) != animal) {
         //    return;
         //}
         animals.remove(animal.getPosition(), animal);
         animal.move(direction, this);
         animals.put(animal.getPosition(), animal);
     }

     public boolean isOccupied(Vector2d position) {
         return animals.containsKey(position);
     }

     public Animal objectAt(Vector2d position) {
         return animals.get(position);
     }

     public boolean canMoveTo(Vector2d position) {
         return position.follows(lowerLeft)
                 && position.precedes(upperRight)
                 && !isOccupied(position);
     }

     public String toString() {
         MapVisualizer mapVisualizer = new MapVisualizer(this);
         return mapVisualizer.draw(lowerLeft, upperRight);
     }
}
