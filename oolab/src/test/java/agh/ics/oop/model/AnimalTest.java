package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {

    @Test
    void initialization() {
        Animal animal1 = new Animal();
        Animal animal2 = new Animal(new Vector2d(1, 1));

        assertEquals(new Vector2d(2, 2), animal1.getPosition());
        assertEquals(MapDirection.NORTH, animal1.getOrientation());

        assertEquals(new Vector2d(1, 1), animal2.getPosition());
        assertEquals(MapDirection.NORTH, animal2.getOrientation());
    }

    @Test
    void isAt() {
        Animal animal1 = new Animal();
        Animal animal2 = new Animal(new Vector2d( 1, 1));

        assertTrue(animal1.isAt(new Vector2d(2, 2)));
        assertTrue(animal2.isAt(new Vector2d(1, 1)));
    }

    @Test
    void move() {
        RectangularMap worldMap = new RectangularMap(5, 5);
        Animal animal1 = new Animal();
        Animal animal2 = new Animal();
        Animal animal3 = new Animal();
        Animal animal4 = new Animal();

        animal1.move(MoveDirection.FORWARD, worldMap);
        animal2.move(MoveDirection.BACKWARD, worldMap);
        animal3.move(MoveDirection.LEFT, worldMap);
        animal4.move(MoveDirection.RIGHT, worldMap);

        assertTrue(animal1.isAt(new Vector2d(2, 3)));
        assertTrue(animal2.isAt(new Vector2d(2, 1)));
        assertEquals(MapDirection.WEST, animal3.getOrientation());
        assertEquals(MapDirection.EAST, animal4.getOrientation());
    }

}