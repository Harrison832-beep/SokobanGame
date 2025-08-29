package main.com.ae2dms.GameObject;

/**
 * Subclass of {@link GameObject} that represents a crate on game board.
 * <p>The {@code getSymbol} method behaves differently when the it is on diamond
 * and when it is not.</p>
 */
public class Crate extends MovableObject {

    /**
     * Crate a new Crate object.
     * <p>Uses constructor from parent {@code MovableObject}.</p>
     * @param onDiamond boolean that tells if the object is on a diamond.
     */
    public Crate(boolean onDiamond) {
        super(onDiamond);
    }

    /**
     * Get the symbol of the crate.
     * <p>If the crate is on a diamond, it returns char 'O',
     * else it will return 'C'</p>
     * @return corresponding char of crate.
     */
    @Override
    public char getSymbol() {
        if (isOnDiamond())
            return CRATE_ON_DIAMOND;

        return CRATE;
    }

}
