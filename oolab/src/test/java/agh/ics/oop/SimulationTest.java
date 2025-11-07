package agh.ics.oop;

import agh.ics.oop.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

class SimulationTest {

    @Test
    void initialization() {
        RectangularMap worldMap = new RectangularMap(5, 5);
        List<MoveDirection> moves = OptionsParser.parse(new String[]{});
        List<Vector2d> positions = List.of(new Vector2d(1, 1));

        Simulation simulation = new Simulation(positions, moves, worldMap);
        List<Animal> animals = simulation.getAnimals();

        assertEquals(
                animals.get(0).getOrientation(),
                MapDirection.NORTH
        );
        assertEquals(
                animals.get(0).getPosition(),
                new Vector2d(1, 1)
        );
    }

    @Test
    void singleAnimal() {
        RectangularMap worldMap = new RectangularMap(5, 5);
        List<Vector2d> positions = List.of(new Vector2d(0, 4));
        List<MoveDirection> moves = OptionsParser.parse(
                new String[] {"f", "r", "b", "f", "f", "f", "l"}
        );

        Simulation simulation = new Simulation(positions, moves, worldMap);
        simulation.run();

        List<Animal> animals = simulation.getAnimals();

        assertEquals(
                MapDirection.NORTH,
                animals.get(0).getOrientation()
        );
        assertEquals(
                new Vector2d(3, 4),
                animals.get(0).getPosition()
        );
    }

    @Test
    void multipleAnimals() {
        RectangularMap worldMap = new RectangularMap(5, 5);
        List<Vector2d> positions = List.of(new Vector2d(0, 4), new Vector2d(1, 1), new Vector2d(3, 2));
        List<MoveDirection> moves = OptionsParser.parse(
                new String[] {"f", "r", "b", "f", "f", "f", "l", "b", "b", "l", "f", "r", "b", "f", "r", "r", "r"}
        );

        Simulation simulation = new Simulation(positions, moves, worldMap);
        simulation.run();
        List<Animal> animals = simulation.getAnimals();

        assertEquals(
                new Vector2d(0, 4),
                animals.get(0).getPosition()
        );
        assertEquals(
                new Vector2d(2, 1),
                animals.get(1).getPosition()
        );
        assertEquals(
                new Vector2d(3, 1),
                animals.get(2).getPosition()
        );
        assertEquals(
                MapDirection.WEST,
                animals.get(0).getOrientation()
        );
        assertEquals(
                MapDirection.SOUTH,
                animals.get(1).getOrientation()
        );assertEquals(
                MapDirection.SOUTH,
                animals.get(2).getOrientation()
        );
    }
}