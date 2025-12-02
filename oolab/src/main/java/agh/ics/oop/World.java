package agh.ics.oop;

import agh.ics.oop.model.*;

import java.sql.SQLOutput;
import java.util.List;
import java.util.ArrayList;

public class World {
    public static void main(String[] args) {
        //args = new String[]{"f", "f", "r", "l", "f", "b"};
        //WorldMap worldMap = new RectangularMap(5, 5);
        WorldMap worldMap = new GrassField(10);
        worldMap.addObserver(new ConsoleMapDisplay());
        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(10, 10));
        Simulation simulation = new Simulation(positions, directions, worldMap);
        simulation.run();

    }
}


