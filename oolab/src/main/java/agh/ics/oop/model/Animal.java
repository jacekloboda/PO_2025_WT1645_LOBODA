package agh.ics.oop.model;

public class Animal {

    private MapDirection orientation;
    private Vector2d position;

    public Animal() {
        this.orientation = MapDirection.NORTH;
        this.position = new Vector2d(2, 2);
    }

    public Animal(Vector2d position) {
        this.orientation = MapDirection.NORTH;
        this.position = position;
    }

    @Override
    public String toString() {
        return position.toString() + " " + orientation.toString();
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

    public void move(MoveDirection direction) {

        Vector2d new_position = new Vector2d(position.getX(), position.getY());

        switch(direction) {
            case MoveDirection.RIGHT -> orientation = orientation.next();
            case MoveDirection.LEFT -> orientation = orientation.previous();
            case MoveDirection.FORWARD -> {
                new_position = new_position.add(orientation.toUnitVector());
                if(isPositionValid(new_position)){
                    this.position = new_position;
                }
            }
            case MoveDirection.BACKWARD -> {
                new_position = new_position.add(orientation.toUnitVector().opposite());
                if(isPositionValid(new_position)){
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
