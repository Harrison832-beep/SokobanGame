package main.com.ae2dms.GameObject;

/**
 * Subclass of {@link GameObject}, represent diamond on the game board.
 */
public class Diamond extends GameObject {

    /**
     * Get symbol of diamond.
     * @return char which is the symbol of diamond
     */
    @Override
    public char getSymbol() {
        return DIAMOND;
    }
}
