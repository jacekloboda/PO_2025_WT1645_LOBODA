package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionParser;
import agh.ics.oop.model.Vector2d;

import java.sql.SQLOutput;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");
        run(OptionParser.optionParser(args));
        System.out.println("Stop");


        Vector2d position1 = new Vector2d(1,2);
        System.out.println(position1);
        Vector2d position2 = new Vector2d(-2, 1);
        System.out.println(position2);
        System.out.println(position1.add(position2));

    }

    static void run(MoveDirection[] args) {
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


