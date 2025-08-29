package main.com.ae2dms;

import javafx.scene.input.KeyCode;
import main.com.ae2dms.Level.Level;
import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.Level.GameGrid;
import main.com.ae2dms.Memory.GameMemory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class GameMemoryTest {
    static GameMemory gameMemory;
    @BeforeAll
    static void setUp() {
        gameMemory = new GameMemory();
    }

    @Test
    void pushStateAndPopState() {
        InputStream in = getClass().getClassLoader().getResourceAsStream("level/SampleGame.skb");
        GameEngine.initializeGameEngine(in);
        GameEngine gameEngine = GameEngine.getInstance();
        Level curLevel = gameEngine.getCurrentLevel();
        GameGrid curGrid = curLevel.getObjectsGrid();

        GameGrid copy = (GameGrid) curGrid.clone();

        gameMemory.pushState(curLevel);
        gameEngine.handleKey(KeyCode.LEFT);

        Level oldState = gameMemory.popState();

        // System.out.println(curGrid);
        gameEngine.setCurrentLevel(oldState);
        curLevel = gameEngine.getCurrentLevel();
        // curGrid = gameEngine.getCurrentLevel().getObjectsGrid();

        // System.out.println(curLevel.getObjectsGrid());
        assertEquals(copy.toString(), curLevel.getObjectsGrid().toString());
    }

}
