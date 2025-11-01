package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector2dTest {

    @Test
    void equals() {
        Vector2d vector1 = new Vector2d(1, 2);
        Vector2d vector2 = new Vector2d(1, 2);
        Vector2d vector3 = new Vector2d(1, 1);

        assertTrue(vector1.equals(vector1));
        assertTrue(vector1.equals(vector2));
        assertFalse(vector1.equals(vector3));
    }

    @Test
    void toStringTest() {
        Vector2d vector1 = new Vector2d(1, 2);

        assertEquals("(1,2)", vector1.toString());
        assertNotEquals("(1,1)", vector1.toString());
    }

    @Test
    void precedes() {
        Vector2d vector1 = new Vector2d(1, 2);
        Vector2d vector2 = new Vector2d(2, 3);
        Vector2d vector3 = new Vector2d(0, 1);

        assertTrue(vector1.precedes(vector2));
        assertFalse(vector1.precedes(vector3));
    }

    @Test
    void follows() {
        Vector2d vector1 = new Vector2d(1, 2);
        Vector2d vector2 = new Vector2d(2, 3);
        Vector2d vector3 = new Vector2d(0, 1);

        assertTrue(vector1.follows(vector3));
        assertFalse(vector1.follows(vector2));
    }

    @Test
    void upperRight() {
        Vector2d vector1 = new Vector2d(1, 3);
        Vector2d vector2 = new Vector2d(2, 0);

        assertEquals(new Vector2d(2, 3), vector1.upperRight(vector2));
        assertNotEquals(vector1, vector2.upperRight(vector1));
    }

    @Test
    void lowerLeft() {
        assertEquals(new Vector2d(1, 2), new Vector2d(1, 3).lowerLeft(new Vector2d(2, 2)));
        assertNotEquals(new Vector2d(1, 2), new Vector2d(1, 2).lowerLeft((new Vector2d(0, 3))));
    }

    @Test
    void add() {
        assertEquals(new Vector2d(1, 2), new Vector2d(1, 1).add(new Vector2d(0, 1)));
        assertNotEquals(new Vector2d(1, 2), new Vector2d(1, 1).add(new Vector2d(1, 1)));
    }

    @Test
    void subtract() {
        assertEquals(new Vector2d(1, 2), new Vector2d(2, 3).subtract(new Vector2d(1, 1)));
        assertNotEquals(new Vector2d(1, 2), new Vector2d(1, 2).subtract(new Vector2d(1, 1)));
    }

    @Test
    void opposite() {
        assertEquals(new Vector2d(1, 2), new Vector2d(-1, -2).opposite());
        assertNotEquals(new Vector2d(1, 2), new Vector2d(1, 2).opposite());
    }


}