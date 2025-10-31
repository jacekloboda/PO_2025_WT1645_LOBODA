package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class OptionsParserTest {

    @Test
    void parseSingle() {
        assertEquals(
                List.of(MoveDirection.FORWARD),
                OptionsParser.parse(new String[]{"f"}));
        assertEquals(
                List.of(MoveDirection.BACKWARD),
                OptionsParser.parse(new String[]{"b"}));
        assertEquals(
                List.of(MoveDirection.LEFT),
                OptionsParser.parse(new String[]{"l"}));
        assertEquals(
                List.of(MoveDirection.RIGHT),
                OptionsParser.parse(new String[]{"r"}));
        assertNotEquals(
                List.of(MoveDirection.LEFT),
                OptionsParser.parse(new String[]{"r"}));
        assertEquals(
                List.of(),
                OptionsParser.parse(new String[]{""}));

    }

    @Test
    void parseMultiple() {
        assertEquals(
                List.of(
                        MoveDirection.FORWARD,
                        MoveDirection.BACKWARD
                ),
                OptionsParser.parse(new String[]{"f", "b"}));
        assertEquals(
                List.of(
                        MoveDirection.RIGHT,
                        MoveDirection.BACKWARD,
                        MoveDirection.LEFT,
                        MoveDirection.BACKWARD
                ),
                OptionsParser.parse(new String[]{"r", "b", "x", "y", "l", "b"}));
        assertEquals(
                List.of(),
                OptionsParser.parse(new String[]{"x", "x", "y", "z"}));
    }
}