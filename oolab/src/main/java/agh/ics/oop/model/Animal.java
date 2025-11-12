package agh.ics.oop.model;

import agh.ics.oop.model.MoveValidator;

public class Animal implements WorldElement {

    private MapDirection orientation = MapDirection.NORTH;
    private Vector2d position;

    public Animal() {
        this.position = new Vector2d(2, 2);
    }

    public Animal(Vector2d position) {
        this.position = position;
    }

    public String toString() {
        return switch(this.orientation) {
            case NORTH -> "N";
            case EAST -> "E";
            case SOUTH -> "S";
            case WEST -> "W";
        };
    }

    public MapDirection getOrientation(){
        return orientation;
    }

    public Vector2d getPosition() {
        return position;
    }

    public boolean isAt(Vector2d position) {
        return this.position.equals(position);
    }

    public void move(MoveDirection direction, MoveValidator moveValidator) {

        Vector2d new_position = new Vector2d(position.getX(), position.getY());

        switch(direction) {
            case MoveDirection.RIGHT -> orientation = orientation.next();
            case MoveDirection.LEFT -> orientation = orientation.previous();
            case MoveDirection.FORWARD -> {
                new_position = new_position.add(orientation.toUnitVector());
                if(moveValidator.canMoveTo(new_position)){
                    this.position = new_position;
                }
            }
            case MoveDirection.BACKWARD -> {
                new_position = new_position.add(orientation.toUnitVector().opposite());
                if(moveValidator.canMoveTo(new_position)){
                    this.position = new_position;
                }
            }
        }
    }

    private boolean isPositionValid(Vector2d position) {
        Vector2d upper_right = new Vector2d(4, 4);
        Vector2d lower_left = new Vector2d(0 ,0);
        return position.upperRight(upper_right).equals(upper_right) && position.lowerLeft(lower_left).equals(lower_left);
    }
}
