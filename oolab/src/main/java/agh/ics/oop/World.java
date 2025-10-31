package agh.ics.oop;

import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.Animal;

import java.sql.SQLOutput;
import java.util.List;
import java.util.ArrayList;

public class World {
    public static void main(String[] args) {
        /*
        System.out.println("Start");
        run(OptionParser.parse(args));
        System.out.println("Stop");


        Vector2d position1 = new Vector2d(1,2);
        System.out.println(position1);
        Vector2d position2 = new Vector2d(-2, 1);
        System.out.println(position2);
        System.out.println(position1.add(position2));

        MapDirection dir = MapDirection.NORTH;

        for(int i=0; i<4; i++){
            System.out.println(dir.toString());
            System.out.println(dir.next());
            System.out.println(dir.previous());
            System.out.println(dir.toUnitVector());
            System.out.println();
            dir = dir.next();

        }

        Animal animal1 = new Animal(new Vector2d(1, 1));
        System.out.println(animal1);
         */

        List<MoveDirection> directions = OptionsParser.parse(args);
        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));
        Simulation simulation = new Simulation(positions, directions);
        simulation.run();
    }

    static void run(List<MoveDirection> args) {
        for (MoveDirection arg : args){
            String message = switch(arg){
                case MoveDirection.FORWARD -> "Zwierzak idzie do przodu\n";
                case MoveDirection.BACKWARD -> "Zwierzak idzie do tylu\n";
                case MoveDirection.RIGHT -> "Zwierzak skreca w prawo\n";
                case MoveDirection.LEFT -> "Zwierzak skreca w lewo\n";
                default -> "";
            };

            System.out.print(message);
        }
    }



}


