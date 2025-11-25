package agh.ics.oop;

import agh.ics.oop.model.*;

import java.sql.SQLOutput;
import java.util.List;
import java.util.ArrayList;

public class World {
    public static void main(String[] args) {
        //args = new String[]{"f", "f", "r", "l", "f", "b"};

        List<Simulation> simulations = new ArrayList<>();
        for(int i = 0; i < 1000; i++){
            WorldMap worldMap = new GrassField(10);
            worldMap.addObserver(new ConsoleMapDisplay());
            List<MoveDirection> directions = OptionsParser.parse(args);
            List<Vector2d> positions = List.of(new Vector2d(1, 1), new Vector2d(5, 5));
            Simulation simulation = new Simulation(positions, directions, worldMap);
            simulations.add(simulation);
        }

        SimulationEngine simulationEngine = new SimulationEngine(simulations);
        simulationEngine.runAsyncInThreadPool();

        System.out.println("System shutdown");
    }
}


