package main.com.ae2dms.Factory;

import main.com.ae2dms.Level.Level;
import main.com.ae2dms.GameEngine.GameEngine;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Factory that create all levels in a game.
 * <p>Reads input game file and create {@link Level} object.</p>
 */
public class LevelFactory {

    /**
     * Parse and store every map of each level and return as Iterable.
     * <p>Create a {@code BufferReader} to read the file and get game objects,
     * map set name, level name. Read each line until the end of file.</p>
     * @param input {@code InputStream} object that contains file contents
     * @return {@code Iterable} of all game levels in the file
     * @throws IOException I/O exception when reading the file
     */
    public Iterable<Level> getLevelSet(InputStream input) throws IOException {
        ArrayList<Level> levels = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(input));

        int levelIndex = 0;
        boolean parsedFirstLevel = false;
        List<String> mapString = new ArrayList<>();
        String levelName = "";

        String line;
        while ((line = reader.readLine()) != null) {

            if (line.contains("MapSetName")) {
                GameEngine.MAP_SET_NAME = line.replace("MapSetName: ", "");
            }
            else if (line.contains("LevelName")) {
                if (parsedFirstLevel) {
                    Level parsedLevel = new Level(levelName, levelIndex++, mapString);
                    levels.add(parsedLevel);
                    mapString.clear();
                } else {
                    parsedFirstLevel = true;
                }

                levelName = line.replace("LevelName: ", "");
            }
            else {
                line = line.trim();
                line = line.toUpperCase();
                if (line.matches(".*W.*W.*")) {
                    mapString.add(line);
                }
            }
        }

        if (mapString.size() != 0) {
            Level parsedLevel = new Level(levelName, levelIndex, mapString);
            levels.add(parsedLevel);
        }


        return levels;
    }

}
