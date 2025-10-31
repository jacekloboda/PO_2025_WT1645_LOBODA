package agh.ics.oop;

import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.Animal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

class SimulationTest {

    @Test
    void initialization() {
        // given
        List<MoveDirection> moves = OptionsParser.parse(new String[]{});
        List<Vector2d> positions = List.of(new Vector2d(1, 1));

        Simulation simulation = new Simulation(positions, moves);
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
        List<Vector2d> positions = List.of(new Vector2d(0, 4));
        List<MoveDirection> moves = OptionsParser.parse(
                new String[] {"f", "r", "b", "f", "f", "f", "l"}
        );

        Simulation simulation = new Simulation(positions, moves);
        simulation.run();

        List<Animal> animals = simulation.getAnimals();

        assertEquals(
                animals.get(0).getOrientation(),
                MapDirection.NORTH
        );
        assertEquals(
                animals.get(0).getPosition(),
                new Vector2d(3, 4)
        );
    }

    @Test
    void multipleAnimals() {
        List<Vector2d> positions = List.of(new Vector2d(0, 4), new Vector2d(1, 1), new Vector2d(3, 2));
        List<MoveDirection> moves = OptionsParser.parse(
                new String[] {"f", "r", "b", "f", "f", "f", "l", "b", "b", "l", "f", "r", "b", "f", "r", "r", "r"}
        );

        Simulation simulation = new Simulation(positions, moves);
        simulation.run();
        List<Animal> animals = simulation.getAnimals();

        assertEquals(
                animals.get(0).getPosition(),
                new Vector2d(0, 4)
        );
        assertEquals(
                animals.get(1).getPosition(),
                new Vector2d(3, 1)
        );
        assertEquals(
                animals.get(2).getPosition(),
                new Vector2d(3, 1)
        );
        assertEquals(
                animals.get(0).getOrientation(),
                MapDirection.WEST
        );
        assertEquals(
                animals.get(1).getOrientation(),
                MapDirection.SOUTH
        );assertEquals(
                animals.get(2).getOrientation(),
                MapDirection.SOUTH
        );
    }
}