package main.com.ae2dms.GameObject;

/**
 * Abstract child class of {@link GameObject} that contains behaviors of movable objects.
 * <p>Movable objects includes {@link Keeper} and {@link Crate}.</p>
 */
public abstract class MovableObject extends GameObject {
    /**
     * Is this object on a diamond?
     */
    protected boolean onDiamond;

    /**
     * Create a new movable object.
     * <p>Its movable field will be true, and also if it is on a diamond is specified
     * when it is created.</p>
     * @param onDiamond If the object is on a diamond.
     */
    public MovableObject(boolean onDiamond) {
        this.movable = true;
        this.onDiamond = onDiamond;
    }

    /**
     * Show if the object is on a diamond.
     * @return true if the object is on a diamond.
     */
    public boolean isOnDiamond() {
        return onDiamond;
    }

    /**
     * Set the object to be on diamond or off diamond.
     * @param onDiamond boolean that if the object is now on diamond or not.
     */
    public void setOnDiamond(boolean onDiamond) {
        this.onDiamond = onDiamond;
    }
}
