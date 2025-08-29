package main.com.ae2dms;

import main.com.ae2dms.Level.Level;
import main.com.ae2dms.GameObject.Crate;
import main.com.ae2dms.GameObject.Floor;
import main.com.ae2dms.GameObject.Keeper;
import main.com.ae2dms.GameObject.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GridMoverTest {
    private Level level;

    @BeforeEach
    void setUp() {
        String map = "W W\n" +
                    "DSW\n" +
                    "WCW\n" +
                    "WDW\n" +
                    "W W";

        ArrayList<String> mapString = new ArrayList<>(Arrays.asList(map.split("\n")));

        level = new Level("Test", 0, mapString);
        // System.out.println(level.getKeeperPosition());
    }

    @Test
    void moveKeeperToFloor() {
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 0) instanceof Floor);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Keeper);

        Point up = new Point(0, -1);

        level.getGridMover().moveObject(level.getKeeperPosition(), up);

        /*
        for (int i = 0; i < 5; i ++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(level.getObjectsGrid().getGameObjectAt(j, i).getSymbol());
            }
            System.out.println();
        }

         */
        // System.out.println(level.getObjectsGrid());


        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 0) instanceof Keeper);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Floor);
    }

    @Test
    void moveKeeperToWall() {
        assertTrue(level.getObjectsGrid().getGameObjectAt(2, 1) instanceof Wall);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Keeper);

        Point right = new Point(1, 0);

        assertFalse(level.getGridMover().moveObject(level.getKeeperPosition(), right));
    }

    @Test
    void moveKeeperToDiamond() {
        assertTrue(level.getObjectsGrid().getGameObjectAt(0, 1) instanceof Floor);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Keeper);

        Point left = new Point(-1, 0);

        level.getGridMover().moveObject(level.getKeeperPosition(), left);

        assertTrue(level.getObjectsGrid().getGameObjectAt(0, 1) instanceof Keeper);
        Keeper keeper = (Keeper) level.getObjectsGrid().getGameObjectAt(0, 1);
        assertTrue(keeper.isOnDiamond());
    }

    @Test
    void moveKeeperToPushCrateToDiamond() {
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 3) instanceof Floor);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 2) instanceof Crate);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Keeper);

        Point down = new Point(0, 1);

        level.getGridMover().moveObject(level.getKeeperPosition(), down);

        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Floor);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 2) instanceof Keeper);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 3) instanceof Crate);
        Keeper keeper = (Keeper) level.getObjectsGrid().getGameObjectAt(1, 2);
        Crate crate = (Crate) level.getObjectsGrid().getGameObjectAt(1, 3);
        assertFalse(keeper.isOnDiamond());
        assertTrue(crate.isOnDiamond());
    }

    @Test
    void moveKeeperToPushCrateOnDiamond() {
        Point down = new Point(0, 1);

        level.getGridMover().moveObject(level.getKeeperPosition(), down);

        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 1) instanceof Floor);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 2) instanceof Keeper);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 3) instanceof Crate);
        Keeper keeper = (Keeper) level.getObjectsGrid().getGameObjectAt(1, 2);
        Crate crate = (Crate) level.getObjectsGrid().getGameObjectAt(1, 3);
        assertFalse(keeper.isOnDiamond());
        assertTrue(crate.isOnDiamond());


        level.getGridMover().moveObject(new Point(1, 2), down);

        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 2) instanceof Floor);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 3) instanceof Keeper);
        assertTrue(level.getObjectsGrid().getGameObjectAt(1, 4) instanceof Crate);
        keeper = (Keeper) level.getObjectsGrid().getGameObjectAt(1, 3);
        crate = (Crate) level.getObjectsGrid().getGameObjectAt(1, 4);
        assertTrue(keeper.isOnDiamond());
        assertFalse(crate.isOnDiamond());
    }
}
