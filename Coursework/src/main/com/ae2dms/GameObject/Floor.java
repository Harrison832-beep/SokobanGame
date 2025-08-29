package main.com.ae2dms.GameObject;

/**
 * Subclass of {@link GameObject} that represents a floor.
 */
public class Floor extends GameObject {

    /**
     * Get symbol of floor object.
     * @return char which is the symbol of floor.
     */
    @Override
    public char getSymbol() {
        return FLOOR;
    }

}
