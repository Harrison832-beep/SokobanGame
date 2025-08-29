package main.com.ae2dms.Manager;

import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.Level.Level;
import main.com.ae2dms.Factory.LevelFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/**
 * Store and manage levels.
 * <p>Perform different operations on its list of {@link Level} objects.
 * Such as getting next level, getting previous level, refresh current level,
 * etc.</p>
 * <p>Part of {@link GameEngine}</p>
 * <p>Use {@link LevelFactory} to parse and construct {@link Level} objects.</p>
 */
public class LevelManager {
    private final ArrayList<Level> levels;

    /**
     * Create a new level manager object that stores and manages all game levels.
     * <p>Use {@code LevelFactory} to parse and get all game levels from game file,
     * store them in an {@code ArrayList}.</p>
     * @param in {@code InputStream} that contains level and map information
     * @throws IOException when parsing file in {@code LevelFactory}
     */
    public LevelManager(InputStream in) throws IOException {
        LevelFactory levelFactory = new LevelFactory();

        this.levels = (ArrayList<Level>) levelFactory.getLevelSet(in);
    }

    /**
     * Get the next level of the given level.
     * <p>Pass in a level, get a copy of the next level of that level.
     * If there is no next leve, return null</p>
     * @param curLevel current level
     * @return next level of the input level if there is next level, otherwise, null
     */
    public Level getNextLevelFrom(Level curLevel) {
        if (curLevel.getIndex() >= levels.size() - 1) {
            return null;
        }

        return levels.get(curLevel.getIndex() + 1).clone();
    }

    /**
     * Get the last level of the given level.
     * <p>Pass in a level, get a copy of the last level of that level.
     * If there is no next leve, return the input level (current level).</p>
     * @param curLevel current level
     * @return last level of the input level if there is a last level.
     */
    public Level getPreviousLevelFrom(Level curLevel) {
        if (curLevel.getIndex() == 0)
            return curLevel;
        return levels.get(curLevel.getIndex() - 1).clone();
    }

    /**
     * Get the first level from all levels.
     * <p>Get the first level from the level list, if the list is empty,
     * return null</p>
     * @return the first level of the list if the list is not empty.
     */
    public Level loadFirstLevel() {
        if (levels.isEmpty())
            return null;
        return levels.get(0).clone();
    }

    /**
     * Reset level of the given level.
     * <p>Get a copy of the given level.</p>
     * @param level current level
     * @return a copy of the level with the same index of the input level.
     */
    public Level curLevel(Level level) {
        return levels.get(level.getIndex()).clone();
    }
}
