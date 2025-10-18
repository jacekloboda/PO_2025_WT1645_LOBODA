package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.OptionParser;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");
        run(OptionParser.optionParser(args));
        System.out.println("Stop");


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


