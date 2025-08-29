package main.com.ae2dms.GameObject;

/**
 * Abstract class that contains basic behavior and attributes of the game objects.
 * <p>Has several public attributes that holds the symbol of each game object.</p>
 */
public abstract class GameObject {
    /**
     * Symbol of keeper
     */
    public static final char KEEPER = 'S';
    /**
     * Symbol of crate
     */
    public static final char CRATE = 'C';
    /**
     * Symbol of wall
     */
    public static final char WALL = 'W';
    /**
     * Symbol of floor
     */
    public static final char FLOOR = ' ';
    /**
     * Symbol of diamond
     */
    public static final char DIAMOND = 'D';
    /**
     * Symbol of create on diamond
     */
    public static final char CRATE_ON_DIAMOND = 'O';

    /**
     * Is this object a movable object? (Keeper or Crate?)
     */
    protected boolean movable;

    /**
     * Check if the object is a {@code MovableObject}.
     * <p>All game object have a field indicating if it is a movable object
     * or other game objects.</p>
     * @return if the object is a {@code MovableObject}.
     */
    public boolean isMovable() {
        return this.movable;
    }

    /**
     * Get the symbol of this game object
     * @return char symbol of this game object.
     */
    public abstract char getSymbol();

}
