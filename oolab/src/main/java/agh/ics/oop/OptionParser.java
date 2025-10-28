package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;

import java.util.ArrayList;
import java.util.List;


public class OptionParser {
    public static List<MoveDirection> parse(String[] args){

        List<MoveDirection> move_directions = new ArrayList<MoveDirection>();
        List<String> test = new List<String>();

        int n = 0;
        for( String arg : args ){
            n = switch( arg ){
                case "f" -> n+1;
                case "b" -> n+1;
                case "l" -> n+1;
                case "r" -> n+1;
                default -> n;
            };
        }

        MoveDirection[] MoveDirections = new MoveDirection[n];

        int it = 0;
        for( String arg : args ){
            switch( arg ){
                case "f" -> MoveDirections[it] = MoveDirection.FORWARD;
                case "b" -> MoveDirections[it] = MoveDirection.BACKWARD;
                case "l" -> MoveDirections[it] = MoveDirection.LEFT;
                case "r" -> MoveDirections[it] = MoveDirection.RIGHT;
                default -> it -= 1;
            }
            it += 1;
        }

        return move_directions;
    }
}
