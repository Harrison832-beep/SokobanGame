package main.com.ae2dms;

import main.com.ae2dms.Level.GameGrid;
import main.com.ae2dms.GameObject.Floor;
import main.com.ae2dms.GameObject.Keeper;
import main.com.ae2dms.Level.Level;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;


import static org.junit.jupiter.api.Assertions.*;

class GameGridTest {

    @Test
    void swapPositionTest() {
        GameGrid gameGrid = new GameGrid(3, 3);

        Point keeperPoint = new Point(1, 0);
        Point floorPoint = new Point(1, 1);
        Keeper keeper = new Keeper(false);
        Floor floor = new Floor();

        gameGrid.putGameObjectAt(keeper, keeperPoint);
        gameGrid.putGameObjectAt(floor, floorPoint);

        assertTrue(gameGrid.getGameObjectAt(keeperPoint) instanceof Keeper);
        assertTrue(gameGrid.getGameObjectAt(floorPoint) instanceof Floor);

        gameGrid.swapPosition(keeper, keeperPoint, floor, floorPoint);

        assertTrue(gameGrid.getGameObjectAt(keeperPoint) instanceof Floor);
        assertTrue(gameGrid.getGameObjectAt(floorPoint) instanceof Keeper);
    }

    @Test
    void testCopy() {
        String map = "W W\n" +
                "DSW\n" +
                "WCW\n" +
                "WDW\n" +
                "W W";

        ArrayList<String> mapString = new ArrayList<>(Arrays.asList(map.split("\n")));

        Level level = new Level("Test", 0, mapString);
        GameGrid grid1 = level.getObjectsGrid();
        GameGrid grid2 = (GameGrid) grid1.clone();

        for (int col = 0; col < grid2.COLUMNS; col ++)
            for (int row = 0; row < grid2.ROWS; row ++)
                assertNotSame(grid2.getGameObjectAt(col, row), grid1.getGameObjectAt(col, row));
    }

}
