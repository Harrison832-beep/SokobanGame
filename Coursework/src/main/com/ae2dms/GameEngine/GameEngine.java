package main.com.ae2dms.GameEngine;

import javafx.scene.input.KeyCode;
import main.com.ae2dms.Level.Level;
import main.com.ae2dms.Level.GameGrid;
import main.com.ae2dms.Level.GridMover;
import main.com.ae2dms.GameObject.GameObject;
import main.com.ae2dms.Manager.LevelManager;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Handles user keys that moves the keeper, as well as loading levels.
 * <p>Engine of the game, which means it handles changes on the game pane. For example,
 * when the current level is complete, it will load the next level for the user to continue
 * the game. When the user presses the keyboard, it moves the keeper.</p>
 */
public class GameEngine {
    /**
     * Game name
     */
    public static final String GAME_NAME = "SokobanFX";
    /**
     * Map set name
     */
    public static String MAP_SET_NAME;
    /**
     * Logger that log messages
     */
    public static GameLogger logger;
    /**
     * Debug mode
     */
    public static boolean debug = false;

    private int movesCount = 0;
    private static GameEngine instance;
    private LevelManager levelManager;
    private Level currentLevel;
    private boolean gameComplete = false;

    // Create a new game engine
    private GameEngine(InputStream input) {
        try {
            logger = new GameLogger();
            this.levelManager = new LevelManager(input);
            this.currentLevel = levelManager.loadFirstLevel();
        } catch (IOException x) {
            System.out.println("Cannot create logger.");
        } catch (NoSuchElementException e) {
            logger.warning("Cannot load the default save file: " + Arrays.toString(e.getStackTrace()));
        }
    }

    /**
     * Return the sole game engine instance, if not declared, throws {@code NoSuchElementException}.
     * @return A {@code GameEngine} instance.
     * @throws NoSuchElementException if game engine doesn't exist.
     */
    public static GameEngine getInstance() {
        if (instance == null) {
            throw new NoSuchElementException("Game engine is not initialized");
        }

        return instance;
    }

    /**
     * Initialize an game engine object.
     * <p>Create a new game engine object and overwrite the current one if
     * not null. This includes initializing game levels and reset level to the first
     * level of the game.</p>
     * @param input {@code InputStream} which has information needed to create the game.
     */
    public static void initializeGameEngine(InputStream input) {
        instance = new GameEngine(input);
    }

    /**
     * Show if the debug mode is activated.
     * @return true if the debug mode is active.
     */
    public static boolean isDebugActive() {
        return debug;
    }

    /**
     * Handle the key when user press the keyboard.
     * <p>When user presses the keyboard, it could any key, if the key is
     * UP, DOWN, LEFT, RIGHT, it will move the keeper. Otherwise it will
     * return directly.</p>
     * @param code key pressed
     */
    public void handleKey(KeyCode code) {
        Point delta;

        switch (code) {
            case UP -> delta = new Point(0, -1);
            case RIGHT -> delta = new Point(1, 0);
            case DOWN -> delta = new Point(0, 1);
            case LEFT -> delta = new Point(-1, 0);
            default -> {
                System.out.println("Not an effective key to move");
                return;
            }
        }

        move(delta);
        if (isDebugActive()) {
            printDebugMessage(code, delta);
        }
    }

    // Print debug message like level name, game board, keeper position, etc.
    private void printDebugMessage(KeyCode code, Point delta) {
        GameGrid currentObjectsGrid = currentLevel.getObjectsGrid();
        Point keeperPoint = currentLevel.getKeeperPosition(); // Keeper's current position
        GameObject keeper = currentObjectsGrid.getGameObjectAt(keeperPoint); // Keeper object
        Point targetObjectPoint = GameGrid.translatePoint(keeperPoint, delta); // Keeper's target position
        GameObject keeperTargetObject = currentObjectsGrid.getGameObjectAt(targetObjectPoint); // Object at target point

        System.out.println("Current level name: " + currentLevel.getName());
        System.out.println("Current level state:");
        System.out.println(currentObjectsGrid.toString());
        System.out.println("Keeper pos: " + keeperPoint);
        System.out.println("Movement source obj: " + keeper);
        System.out.printf("Target object: %s at [%s]", keeperTargetObject, targetObjectPoint);
        System.out.println(code);
        System.out.println("-----------------------------------------------------------------------------------------\n");
    }

    /**
     * Move keeper to new position.
     * <p>Use {@code GridMover} to move the keeper.</p>
     * <p>If the user is moved, update its position,
     * if the level is complete (last crate is pushed to diamond),
     * it loads the next level.</p>
     * @param delta direction to move (dx, dy)
     */
    private void move(Point delta) {
        if (isGameComplete())
            return;

        GridMover gridMover = currentLevel.getGridMover();
        Point keeperPoint = currentLevel.getKeeperPosition(); // Keeper's current position

        boolean keeperMoved = gridMover.moveObject(keeperPoint, delta);
        if (keeperMoved) {
            keeperPoint.translate((int) delta.getX(), (int) delta.getY());
            movesCount++;
            if (currentLevel.isComplete()) {
                if (isDebugActive()) {
                    System.out.println("Level complete!");
                }

                loadNextLevel();
            }
        }
    }

    /**
     * Is the game complete?
     * @return If the game is complete
     */
    public boolean isGameComplete() {
        return gameComplete;
    }

    /**
     * Set level to the next level.
     * <p>Take a copy of the next level from {@code LevelManager},
     * if all levels are completed, it set game as completed.</p>
     */
    public void loadNextLevel() {
        Level curLevel = this.currentLevel.clone();
        Level nextLevel = levelManager.getNextLevelFrom(currentLevel);

        if (nextLevel == null) {
            this.gameComplete = true;
            System.out.println("Levels are exhausted");
            this.currentLevel = curLevel;
            // resetCurrentLevel();
        } else {
            this.currentLevel = nextLevel;
        }
    }

    /**
     * Get previous level of map set.
     * <p>If there is no previous level, return the current level and reset level.</p>
     */
    public void loadPreLevel() {
        if (currentLevel == null)
            throw new IllegalStateException("Cannot get previous level because current level is null");

        this.currentLevel = levelManager.getPreviousLevelFrom(currentLevel);
        resetCurrentLevel();
    }

    /**
     * Reload the current level to start from the beginning.
     * <p>If the game is marked as completed, it will reset it to false.</p>
     * <p>If there is no current level, it doesn't do anything.</p>
     */
    public void resetCurrentLevel() {
        if (currentLevel == null)
            return;

        this.currentLevel = levelManager.curLevel(currentLevel);
        if (gameComplete)
            this.gameComplete = false;
    }

    /**
     * Get current level of the game.
     * @return Level object, current level
     */
    public Level getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Set current level of the game to a given level object.
     * <p>Used by {@code onClickUndo}, when {@code GameMemory} pops a previous state,
     * the controller will call this method to trace back to the previous state.</p>
     * <p>If the game is undo from the state of game complete, it sets the game complete field
     * to false.</p>
     * @param level Level object
     */
    public void setCurrentLevel(Level level) {
        this.currentLevel = level;

        if (!level.isComplete())
            gameComplete = false;
    }

    /**
     * Get logger of the game.
     * @return A {@code GameLogger} object
     */
    public GameLogger getLogger() {
        return logger;
    }

    /**
     * Activate or deactivate {@code debug}.
     * <p>Invert debug field when this method is called</p>
     */
    public void toggleDebug() {
        debug = !debug;
    }

    /**
     * Get level manager associated with game engine
     * @return {@code LevelManager} object
     */
    public LevelManager getLevelManager() {
        return levelManager;
    }

    /**
     * Get moves count.
     * @return number of moves so far.
     */
    public int getMovesCount() {
        return movesCount;
    }
}
