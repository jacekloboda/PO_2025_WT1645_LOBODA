package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GrassFieldTest {
    @Test
    void generateGrass() {
        WorldMap worldMap = new GrassField(10);
        assertEquals(10, worldMap.getElements().size());

        for( WorldElement element : worldMap.getElements() ) {
            assertTrue(element.getPosition().follows(new Vector2d(0, 0)));
            assertTrue(element.getPosition().precedes(new Vector2d(10, 10)));
        }
    }

    @Test
    void objectAt() {
        WorldMap worldMap = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(1, 1));
        worldMap.place(animal1);

        for( WorldElement element : worldMap.getElements() ) {
            assertEquals(element, worldMap.objectAt(element.getPosition()));
        }
    }

    @Test
    void getElements() {
        AbstractWorldMap worldMap = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(1 ,1));
        Animal animal2 = new Animal(new Vector2d(2, 4));
        Animal animal3 = new Animal(new Vector2d(-1, -1));

        worldMap.place(animal1);
        worldMap.place(animal2);
        worldMap.place(animal3);

        for( WorldElement element : worldMap.getElements() ) {
            assertEquals(element, worldMap.objectAt(element.getPosition()));
        }
    }

    @Test
    void isOccupied() {
        WorldMap worldMap = new GrassField(10);
        for( WorldElement element : worldMap.getElements() ) {
            assertFalse(worldMap.isOccupied(element.getPosition()));
        }

        Animal animal1 = new Animal(new Vector2d(1, 1));
        Animal animal2 = new Animal(new Vector2d(100, 200));
        worldMap.place(animal1);
        worldMap.place(animal2);

        assertTrue(worldMap.isOccupied(animal1.getPosition()));
        assertTrue(worldMap.isOccupied(animal2.getPosition()));
    }

    @Test
    void place() {
        WorldMap worldMap = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(worldMap.getElements().get(0).getPosition().getX(), worldMap.getElements().get(0).getPosition().getY()));
        Animal animal2 = new Animal(new Vector2d(1, animal1.getPosition().getY()+1));
        Animal animal3 = new Animal(new Vector2d(1, animal1.getPosition().getY()+1));

        assertDoesNotThrow(()->worldMap.place(animal1));
        assertDoesNotThrow(()->worldMap.place(animal2));
        assertThrows(IncorrectPositionException.class, ()->worldMap.place(animal3));

    }

    @Test
    void Move() {
        WorldMap worldMap = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(0 ,0));
        Animal animal2 = new Animal(new Vector2d(0, 2));

        worldMap.place(animal1);
        worldMap.place(animal2);
        worldMap.move(animal1, MoveDirection.FORWARD);
        worldMap.move(animal1, MoveDirection.RIGHT);
        worldMap.move(animal1, MoveDirection.FORWARD);
        worldMap.move(animal2, MoveDirection.FORWARD);

        assertEquals(animal1, worldMap.objectAt(new Vector2d(1, 1)));
        assertEquals(animal2, worldMap.objectAt(new Vector2d(0, 3)));
        assertNull(worldMap.objectAt(new Vector2d(0 ,0)));
    }



}