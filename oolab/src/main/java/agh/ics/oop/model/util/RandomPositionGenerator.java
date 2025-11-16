package agh.ics.oop.model.util;

import agh.ics.oop.model.GrassField;
import agh.ics.oop.model.Vector2d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Random;
import java.lang.Math;

/**
 * Fisher-Yates Algorithm
 */

public class RandomPositionGenerator implements Iterable<Vector2d> {
    private final int maxWidth;
    private final int maxHeight;
    private final int grassCount;
    private final int size;


    public RandomPositionGenerator(int maxWidth, int maxHeight, int grassCount) {
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        this.grassCount = grassCount;
        this.size = maxWidth * maxHeight;
    }

    public Iterator<Vector2d> iterator() {
        return new Iterator<Vector2d>() {

            private final int[] array =  new int[size];
            private int randomIndex;
            private int ind = 0;
            private Random random = new Random();
            {
                for(int i = 0; i < size; i++) {
                array[i] = i;
                }
            }

            public boolean hasNext() {
                return ind < grassCount;
            }

            public Vector2d next() {
                if(!hasNext()) {
                    throw new NoSuchElementException("Next Position Not Available");
                }
                
                randomIndex = ind + random.nextInt(size - ind);
                int tmp = array[ind];
                array[ind] = array[randomIndex];
                array[randomIndex] = tmp;
                int value = array[ind];
                Vector2d position = new Vector2d(value%maxWidth, value/maxHeight);
                ind++;
                return position;
            }
        };
    }
}
