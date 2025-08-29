package main.com.ae2dms;

import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.Level.Level;
import org.junit.Test;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test important operations of {@link Level} object, which are constructors.
 */
public class LevelTest {

    /**
     * Test if the Level constructor can work without error
     */
    @Test
    public void testConstructor() {
        InputStream in = getClass().getClassLoader().getResourceAsStream("level/SampleGame.skb");
        try {
            GameEngine.initializeGameEngine(in);
            GameEngine engine = GameEngine.getInstance();
        } catch (Exception e) {
            fail("There shouldn't be an error: " + e.toString());
        }
    }

    /**
     * Test the copy constructor of {@code Level} object.
     * <p>Aim to make sure that a deep copy is performed on
     * the {@code Level} object </p>
     */
    @Test
    public void testCopy() {
        String map = "W W\n" +
                "DSW\n" +
                "WCW\n" +
                "WDW\n" +
                "W W";

        ArrayList<String> mapString = new ArrayList<>(Arrays.asList(map.split("\n")));

        Level level1 = new Level("Test", 0, mapString);

        Level level2 = level1.clone();

        assertNotSame(level1, level2);
        assertEquals(level1.toString(), level2.toString());

        assertNotSame(level1.getObjectsGrid(), level2.getObjectsGrid());
        assertEquals(level1.getObjectsGrid().toString(), level2.getObjectsGrid().toString());

        assertNotSame(level1.getKeeperPosition(), level2.getKeeperPosition());
        assertEquals(level1.getKeeperPosition(), level2.getKeeperPosition());

        assertNotSame(level1.getGridMover(), level2.getGridMover());
    }

}
