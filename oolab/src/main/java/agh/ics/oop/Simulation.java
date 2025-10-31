package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;

import java.util.ArrayList;
import java.util.List;

public class Simulation {

    private List<Vector2d> positions;
    private List<MoveDirection> moves;
    private List<Animal> animals;

    public Simulation(List<Vector2d> positions, List<MoveDirection> moves) {
        this.positions = positions;
        this.moves = moves;
        this.animals = new ArrayList<>();

        for(Vector2d position : positions) {
            this.animals.add(new Animal(position));
        }
    }

    public void run() {
        int animalCount = animals.size();
        int currentAnimal = 0;

        for (MoveDirection move : moves) {
            animals.get(currentAnimal).move(move);
            System.out.println("Zwierze " + currentAnimal + ": " + animals.get(currentAnimal).getPosition().toString());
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
