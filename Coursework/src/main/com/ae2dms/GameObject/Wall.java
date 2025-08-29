package main.com.ae2dms.GameObject;

/**
 * Subclass of {@link GameObject} that represents a wall.
 */
public class Wall extends GameObject {

    /**
     * Get symbol of wall object.
     * @return char which is the symbol of wall.
     */
    @Override
    public char getSymbol() {
        return WALL;
    }
}
