package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapDirectionTest {

    @Test
    void nextMethod() {
        assertEquals(MapDirection.EAST, MapDirection.NORTH.next());
        assertEquals(MapDirection.SOUTH, MapDirection.EAST.next());
        assertEquals(MapDirection.WEST, MapDirection.SOUTH.next());
        assertEquals(MapDirection.NORTH, MapDirection.WEST.next());
    }

    @Test
    void previusMethod() {
        assertEquals(MapDirection.WEST, MapDirection.NORTH.previus());
        assertEquals(MapDirection.NORTH, MapDirection.EAST.previus());
        assertEquals(MapDirection.EAST, MapDirection.SOUTH.previus());
        assertEquals(MapDirection.SOUTH, MapDirection.WEST.previus());
    }

}