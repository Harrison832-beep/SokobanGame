package main.com.ae2dms.Level;

import main.com.ae2dms.Factory.GameObjectFactory;
import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.GameObject.GameObject;

import java.awt.*;
import java.util.Iterator;
import java.util.List;

/**
 * Level of the game
 * <p>Holds two game grids, one for only diamonds, one for other game objects.
 * Each level object is associated with a {@link GridMover}.</p>
 * <p>Can be copied.</p>
 */
public final class Level implements Cloneable {
    private final GameGrid objectsGrid;
    private final GameGrid diamondsGrid;
    private final GridMover gridMover;
    private Point keeperPoint = new Point(0, 0);

    private final String name;
    private final int index;
    private int numberOfDiamonds = 0;

    /**
     * Create a new level object.
     * <p>Use {@code GameFactory} to create game object to store into game grids.</p>
     * @param levelName name of the level.
     * @param levelIndex index of the level.
     * @param mapString raw string representation of the map.
     */
    public Level(String levelName, int levelIndex, List<String> mapString) {
        if (GameEngine.isDebugActive()) {
            System.out.printf("[ADDING LEVEL] LEVEL [%d]: %s\n", levelIndex, levelName);
        }

        GameObjectFactory factory = new GameObjectFactory();

        this.name = levelName;
        this.index = levelIndex;

        int rows = mapString.size();
        int columns = mapString.get(0).trim().length();

        this.objectsGrid = new GameGrid(columns, rows);
        this.diamondsGrid = new GameGrid(columns, rows);
        this.gridMover = new GridMover(this);

        for (int col = 0; col < columns; col++) {
            for (int row = 0; row < rows; row++) {
                char symbol = mapString.get(row).charAt(col);
                GameObject curTile = factory.getGameObject(symbol);

                if (symbol == GameObject.DIAMOND) {
                    numberOfDiamonds++;
                    diamondsGrid.putGameObjectAt(curTile, col, row);
                    curTile = factory.getGameObject(GameObject.FLOOR);
                }

                if (symbol == GameObject.KEEPER)
                    keeperPoint = new Point(col, row);

                objectsGrid.putGameObjectAt(curTile, col, row);
            }
        }
    }

    /**
     * Create a new level object using given level object.
     * <p>A copy constructor that creates a new level object by copying all attributes of the input
     * level object</p>
     * @param level level object to be copied.
     */
    public Level(Level level) {
        this.objectsGrid = (GameGrid) level.objectsGrid.clone();
        this.diamondsGrid = (GameGrid) level.diamondsGrid.clone();
        this.keeperPoint = new Point(level.keeperPoint);
        this.gridMover = new GridMover(this);

        this.numberOfDiamonds = level.numberOfDiamonds;
        this.index = level.index;
        this.name = level.name;
    }

    /**
     * Is the current level complete? i.e. Each diamond has a crate on them.
     * <p>Iterate through each cell and count the number of crates on diamonds.</p>
     * @return If the level is completed
     */
    public boolean isComplete() {
        int cratedDiamondsCount = 0;

        for (int col = 0; col < objectsGrid.COLUMNS; col ++)
            for (int row = 0; row < objectsGrid.ROWS; row ++)
                if (objectsGrid.getGameObjectAt(col, row).getSymbol() == 'O')
                    cratedDiamondsCount++;

        return cratedDiamondsCount >= numberOfDiamonds;
    }


    /**
     * Map name of the current level.
     * @return A string for the name of the current map.
     */
    public String getName() {
        return name;
    }

    /**
     * Index of the current level in level list.
     * @return Integer represents the number of the current level in the whole map set.
     */
    public int getIndex() {
        return index;
    }

    /**
     * Get the game grid which contains all {@code GameObject} except diamonds.
     * @return {@code GameGrid} that contains no diamond but every other {@code GameObject}.
     */
    public GameGrid getObjectsGrid() {
        return objectsGrid;
    }

    /**
     * Get the game grid which contains only {@code Diamond} objects.
     * @return {@code GameGrid} that contains only diamonds.
     */
    public GameGrid getDiamondsGrid() {
        return diamondsGrid;
    }

    /**
     * Get string representation of level object.
     * <p>Build a string with level name, level index.</p>
     * @return String representation of the level object.
     */
    @Override
    public String toString() {
        return "Level name: " +
                name +
                System.lineSeparator() +
                "Level index: " +
                index +
                System.lineSeparator();
    }

    /**
     * Get iterator of the level object.
     * <p>The iterator iterates through all game grids and return objects that's necessary to
     * be shown.</p>
     * @return a {@code GridIterator} object.
     */
    public Iterator<GameObject> iterator() {
        return new GridIterator();
    }

    /**
     * Get the grid mover associated with the level object.
     * @return the {@code GridMover} object.
     */
    public GridMover getGridMover() {
        return this.gridMover;
    }

    /**
     * Get keeper's current position on the game board.
     * @return point of the keeper.
     */
    public Point getKeeperPosition() {
        return keeperPoint;
    }

    // Iterator class that iterates each grid cell.
    private class GridIterator implements Iterator<GameObject> {
        int column;
        int row;

        @Override
        public boolean hasNext() {
            return !(row == objectsGrid.ROWS - 1 && column == objectsGrid.COLUMNS);
        }

        @Override
        public GameObject next() {
            if (column >= objectsGrid.COLUMNS) {
                column = 0;
                row++;
            }

            GameObject object = objectsGrid.getGameObjectAt(column, row);
            GameObject diamond = diamondsGrid.getGameObjectAt(column, row);
            column++;

            if (diamond == null || object.isMovable())
                return object;

            return diamond;
        }
    }

    /**
     * Copy this level object.
     * <p>Use the copy constructor to copy the entire level object and return.</p>
     * @return a copy of this level object.
     */
    public Level clone() {
        Level copy;
        copy = new Level(this);
        return copy;
    }

}
