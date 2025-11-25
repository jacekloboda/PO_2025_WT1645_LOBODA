package agh.ics.oop.model;

public interface WorldElement {

    // returns position on the map
    public Vector2d getPosition();

    // returns graphic representation of given element
    public String toString();
}
