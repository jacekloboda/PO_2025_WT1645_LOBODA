package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class OptionParserTest {

    @Test
    void parseSingle() {
        assertArrayEquals(
                new MoveDirection[]{MoveDirection.FORWARD},
                OptionParser.parse(new String[]{"f"}));
        assertArrayEquals(
                new MoveDirection[]{MoveDirection.BACKWARD},
                OptionParser.parse(new String[]{"b"}));
        assertArrayEquals(
                new MoveDirection[]{MoveDirection.LEFT},
                OptionParser.parse(new String[]{"l"}));
        assertArrayEquals(
                new MoveDirection[]{MoveDirection.RIGHT},
                OptionParser.parse(new String[]{"r"}));
        assertFalse(Arrays.equals(
                new MoveDirection[]{MoveDirection.LEFT},
                OptionParser.parse(new String[]{"r"})));
        assertArrayEquals(
                new MoveDirection[]{},
                OptionParser.parse(new String[]{""}));

    }

    @Test
    void parseMultiple() {
        assertArrayEquals(
                new MoveDirection[]{
                        MoveDirection.FORWARD,
                        MoveDirection.BACKWARD
                },
                OptionParser.parse(new String[]{"f", "b"}));
        assertArrayEquals(
                new MoveDirection[]{
                        MoveDirection.RIGHT,
                        MoveDirection.BACKWARD,
                        MoveDirection.LEFT,
                        MoveDirection.BACKWARD
                },
                OptionParser.parse(new String[]{"r", "b", "x", "y", "l", "b"}));
        assertArrayEquals(
                new MoveDirection[]{},
                OptionParser.parse(new String[]{"x", "x", "y", "z"}));
    }
}