package main.com.ae2dms.GameObject;

/**
 * Subclass of {@link MovableObject} that represents the keeper.
 * <p>The {@code getSymbol} method behaves the same regardless the keeper
 * is on a diamond or not.</p>
 */
public class Keeper extends MovableObject {
    /**
     * Crate a new keeper object.
     * <p>Uses constructor from parent {@code MovableObject}.</p>
     * @param onDiamond boolean that tells if the keeper is on a diamond.
     */
    public Keeper(boolean onDiamond) {
        super(onDiamond);
    }

    /**
     * Get symbol of keeper object
     * @return char symbol of keeper.
     */
    public char getSymbol() {
        return KEEPER;
    }
}
