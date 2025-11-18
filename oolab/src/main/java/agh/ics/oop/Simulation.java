package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class Simulation {

    private final List<Vector2d> positions;
    private final List<MoveDirection> moves;
    private final List<Animal> animals;
    private final WorldMap worldMap;

    public Simulation(List<Vector2d> positions, List<MoveDirection> moves, WorldMap worldMap) {
        this.positions = positions;
        this.moves = moves;
        this.animals = new ArrayList<>();
        this.worldMap = worldMap;

        for(Vector2d position : positions) {
            this.animals.add(new Animal(position));
        }
    }

    public void run() {
        int animalCount = animals.size();
        int currentAnimal = 0;

        for (MoveDirection move : moves) {
            //animals.get(currentAnimal).move(move);
            //System.out.println("Zwierze " + currentAnimal + ": " + animals.get(currentAnimal).getPosition().toString());
            worldMap.move(animals.get(currentAnimal), move);
            System.out.println(worldMap);
            currentAnimal = (currentAnimal+1)%animalCount;
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public List<Vector2d> getPositions() {
        return positions;
    }

    public List<MoveDirection> getMoves() {
        return moves;
    }

}
