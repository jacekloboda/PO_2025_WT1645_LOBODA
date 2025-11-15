package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GrassTest {
    @Test
    void getPosition() {
        Grass grass1 = new Grass(new Vector2d(1, 2));
        Grass grass2 = new Grass(new Vector2d(-10, 100));

        assertEquals(new Vector2d(1, 2), grass1.getPosition());
        assertEquals(new Vector2d(-10, 100), grass2.getPosition());
        assertNotEquals(grass1.getPosition(), grass2.getPosition());
    }
}