package main.com.ae2dms.Level;

import main.com.ae2dms.Factory.GameObjectFactory;
import main.com.ae2dms.GameObject.GameObject;

import java.awt.*;

/**
 * Class that holds all {@link GameObject}.
 * <p>It also has some operations on changing the position of the game objects,
 * getting the position of the game objects, etc.
 * {@link GridMover} makes use of those methods to complete the moves.</p>
 * <p>Can be copied using the {@code clone} method, which makes use of the copy
 * constructor.</p>
 */
public class GameGrid implements Cloneable {
    /**
     * Number of columns of the game grid
     */
    public final int COLUMNS;
    /**
     * Number of rows of the game grid
     */
    public final int ROWS;

    private final GameObject[][] gameObjects;

    /**
     * Create a new GameGrid object with specified size (column * row).
     * <p>Create a game grid and initialize public fields COLUMNS and ROWS to parameters,
     * as well as an empty game object matrix.</p>
     * @param columns Column the game grid has
     * @param rows Row the game grid has
     */
    public GameGrid(int columns, int rows) {
        COLUMNS = columns;
        ROWS = rows;

        // Initialize the grid matrix
        gameObjects = new GameObject[COLUMNS][ROWS];
    }

    /**
     * Create a new game grid object given another game grid.
     * <p>This is a copy constructor that basically copies another constructor,
     * including all the game objects in the 2d array.</p>
     * @param gameGrid Another game grid object
     */
    public GameGrid(GameGrid gameGrid) {
        this.COLUMNS = gameGrid.COLUMNS;
        this.ROWS = gameGrid.ROWS;
        this.gameObjects = new GameObject[COLUMNS][ROWS];

        GameObjectFactory factory = new GameObjectFactory();

        for (int col = 0; col < COLUMNS; col ++) {
            for (int row = 0; row < ROWS; row++) {
                GameObject object = gameGrid.gameObjects[col][row];
                if (object != null)
                    this.gameObjects[col][row] = factory.getGameObject(object.getSymbol());
            }
        }
    }


    /**
     * Get game object at position (col, row).
     * <p>Returns a pointer to the game object in the 2d array. An exception
     * will be thrown if the specified position is out of the boundaries of the current map.</p>
     * @param col Column of the game object
     * @param row Row of the game object
     * @return A game object
     * @throws ArrayIndexOutOfBoundsException If the point is not on the map
     */
    public GameObject getGameObjectAt(int col, int row) throws ArrayIndexOutOfBoundsException {
        if (isPointOutOfBounds(col, row)) {
            throw new ArrayIndexOutOfBoundsException("The point [" + col + ":" + row + "] is outside the map.");
        }

        return gameObjects[col][row];
    }

    /**
     * Get game object by point.
     * <p>Get game object using a {@code Point} object, inside which (col, row) are specified.</p>
     * @param p A Point object
     * @return A game object
     */
    public GameObject getGameObjectAt(Point p) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }

        return getGameObjectAt((int) p.getX(), (int) p.getY());
    }

    /**
     * Place a {@code gameObject} at position (col, row).
     * <p>Set pointer at location (col, row) in 2d array to point to the game object
     * passed in. If the location is out of the boundaries of the game map, an
     * {@code IllegalArgumentException} will be thrown.</p>
     * @param gameObject A game object
     * @param col x-coordinate
     * @param row y-coordinate
     */
    public void putGameObjectAt(GameObject gameObject, int col, int row) {
        if (isPointOutOfBounds(col, row)) {
            throw new IllegalArgumentException("Point out of bounds: (" + col + ", " + row + ")");
        }

        gameObjects[col][row] = gameObject;
    }


    /**
     * Place {@code gameObject} at a point (x, y).
     * <p>It calls another overloading method {@code putGameObjectAt}, passing in
     * the (col, row) of the {@code Point}.</p>
     * @param gameObject A game object
     * @param p A {@code Point} object
     */
    public void putGameObjectAt(GameObject gameObject, Point p) {
        if (p != null) {
            putGameObjectAt(gameObject, (int) p.getX(), (int) p.getY());
        }
    }

    // Check if a point (x, y) is out of bound
    private boolean isPointOutOfBounds(int x, int y) {
        return (x < 0 || y < 0 || x >= COLUMNS || y >= ROWS);
    }

    /**
     * Swap position of two game objects.
     * <p>Use method {@code putGameObjectAt} to swap position. Each point is copied before
     * the swap.</p>
     * @param object1 first game object.
     * @param object2 another game object.
     * @param p1 position of the first game object.
     * @param p2 position of the second game object.
     */
    public void swapPosition(GameObject object1, Point p1, GameObject object2, Point p2) {
        Point copy1 = new Point(p1);
        Point copy2 = new Point(p2);
        putGameObjectAt(object1, copy2);
        putGameObjectAt(object2, copy1);
    }

    /**
     * Print game grid object in string representation.
     * <p>Get all game objects by looping over all rows and columns.
     * The inner loop iterates columns, the outer loop iterates rows.
     * Each game object is obtained at (col, row).</p>
     * @return String representation of the game grid object
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(gameObjects.length);

        for (int row = 0; row < ROWS; row ++) {
            for (int col = 0; col < COLUMNS; col ++) {
                GameObject gameObject = gameObjects[col][row];
                if (gameObject == null)
                    sb.append('=');
                else
                    sb.append(gameObject.getSymbol());
            }
            sb.append('\n');
        }

        return sb.toString();
    }

    /**
     * Take target's current location and its intended move
     * get a new point representing the object's new location.
     * <p>The source point is copied first, then translate with the delta point. (dx, dy).</p>
     * @param sourceLocation Object's current location
     * @param delta Object's move (dx, dy)
     * @return Moved point object (x+dx, y+dy)
     */
    public static Point translatePoint(Point sourceLocation, Point delta) {
        Point translatedPoint = new Point(sourceLocation);
        translatedPoint.translate((int) delta.getX(), (int) delta.getY());
        return translatedPoint;
    }

    /**
     * Copy entire game grid and return the copy.
     * @return copy of this game grid.
     */
    public Object clone() {
        return new GameGrid(this);
    }
}
