package agh.ics.oop.model;

import agh.ics.oop.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangularMapTest {

    @Test
    void place() {
        WorldMap worldMap = new RectangularMap(5, 5);
        Animal animal1 = new Animal(new Vector2d(1, 1));
        Animal animal2 = new Animal(new Vector2d(3, 4));
        Animal animal3 = new Animal(new Vector2d(1, 1));
        Animal animal4 = new Animal(new Vector2d(10, 10));

        assertDoesNotThrow(()->worldMap.place(animal1));
        assertDoesNotThrow(()->worldMap.place(animal2));
        assertThrows(IncorrectPositionException.class, ()-> worldMap.place(animal3));
        assertThrows(IncorrectPositionException.class, ()->worldMap.place(animal4));
    }

    @Test
    void IsOccupied() {
        WorldMap worldMap = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(1, 1));

        worldMap.place(animal);

        assertTrue(worldMap.isOccupied(new Vector2d(1, 1)));
        assertFalse(worldMap.isOccupied(new Vector2d(0 ,0)));
        assertFalse(worldMap.isOccupied(new Vector2d(10, 10)));
    }

    @Test
    void CanMoveTo() {
        WorldMap worldMap = new RectangularMap(5 ,5);
        Animal animal = new Animal(new Vector2d(2, 2));

        worldMap.place(animal);

        assertTrue(worldMap.canMoveTo(new Vector2d(0,0 )));
        assertFalse(worldMap.canMoveTo(new Vector2d(2, 2)));
        assertFalse(worldMap.canMoveTo(new Vector2d(10, 10)));
    }

    @Test
    void ObjectAt() {
        WorldMap worldMap = new RectangularMap(5 ,5);
        Animal animal1 = new Animal(new Vector2d(1, 1));
        Animal animal2 = new Animal(new Vector2d(4, 4));
        Animal animal3 = new Animal(new Vector2d(0 ,2));

        worldMap.place(animal1);
        worldMap.place(animal2);
        worldMap.place(animal3);

        assertEquals(animal1, worldMap.objectAt(new Vector2d(1, 1)));
        assertEquals(animal2, worldMap.objectAt(new Vector2d(4, 4)));
        assertNotEquals(animal3, worldMap.objectAt(new Vector2d(1, 1)));
    }

    @Test
    void Move() {
        WorldMap worldMap = new RectangularMap(3, 3);
        Animal animal1 = new Animal(new Vector2d(0 ,0));
        Animal animal2 = new Animal(new Vector2d(0, 2));

        worldMap.place(animal1);
        worldMap.place(animal2);
        worldMap.move(animal1, MoveDirection.FORWARD);
        worldMap.move(animal1, MoveDirection.RIGHT);
        worldMap.move(animal1, MoveDirection.FORWARD);
        worldMap.move(animal2, MoveDirection.FORWARD);

        assertEquals(animal1, worldMap.objectAt(new Vector2d(1, 1)));
        assertEquals(animal2, worldMap.objectAt(new Vector2d(0, 2)));
        assertNull(worldMap.objectAt(new Vector2d(0 ,0)));
    }

    @Test
    void getElements() {
        AbstractWorldMap worldMap = new RectangularMap(5, 5);
        Animal animal1 = new Animal(new Vector2d(1 ,1));
        Animal animal2 = new Animal(new Vector2d(2, 4));
        Animal animal3 = new Animal(new Vector2d(-1, -1));

        worldMap.place(animal1);
        worldMap.place(animal2);

        assertTrue(worldMap.getElements().contains(animal1));
        assertTrue(worldMap.getElements().contains(animal2));
        assertFalse(worldMap.getElements().contains(animal3));
    }
}