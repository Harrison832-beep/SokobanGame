package main.com.ae2dms.Manager;

import javafx.stage.FileChooser;
import javafx.stage.Stage;
import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.Level.Level;
import main.com.ae2dms.Level.GameGrid;
import main.com.ae2dms.GameObject.GameObject;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Iterator;

/**
 * Manage operations like saving file and loading files.
 * <p>Has two kinds of load file operations, one is letting
 * the user to choose a file to load (game file) through
 * {@link FileChooser}. The other is loading score file to
 * display when the game is complete.</p>
 */
public class FileManager {

    /**
     * Save current score to file if it is highest 3.
     * <p>First load the score file to read highest scores so far,
     * if the player score is higher than any of the scores currently stored,
     * it will be saved to the file.</p>
     * @param movesCount player's total moves taken to complete the game.
     * @throws IOException Exception when reading file.
     */
    public void saveScore(int movesCount) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(loadScoresFile("score/scores.txt")));

        String line;
        int i = 0;
        Integer[] scores = new Integer[3];
        while ((line = reader.readLine()) != null) {
            scores[i++] = Integer.parseInt(line);
        }

        URL filePath = getClass().getClassLoader().getResource("score/scores.txt");
        File scoreFile = null;
        try {
            assert filePath != null;
            scoreFile = new File(filePath.toURI());
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }

        PrintWriter writer = null;
        try {
            assert scoreFile != null;
            writer = new PrintWriter(scoreFile);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        assert writer != null;

        for (Integer score : scores) {
            if (score == null) {
                writer.println(movesCount);
                break;
            }
            if (score > movesCount) {
                writer.println(movesCount);
            } else {
                writer.println(score);
            }
        }

        writer.close();
    }

    /**
     * Load score file as input stream.
     * @param path path to the score file
     * @return the score file
     */
    public InputStream loadScoresFile(String path) {
        return getClass().getClassLoader().getResourceAsStream(path);
    }

    /**
     * Use file chooser to choose game file to load.
     * <p>Use primary stage to pops window asking user to choose a file then return.</p>
     * @param primaryStage stage.
     * @return game file.
     */
    public File loadFile(Stage primaryStage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Save File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Sokoban save file", "*.skb"));

        return fileChooser.showOpenDialog(primaryStage);
    }

    /**
     * Save game file to location of user's choice.
     * <p>Use primary stage to show window to user letting the user choose where
     * to save the file and file name.</p>
     * <p>It will save the current level with current state. Then also save subsequent levels
     * from current level. The current level will be recognized as the first level next time
     * the level is loaded.</p>
     * @param primaryStage stage.
     * @param gameEngine game engine.
     */
    public void saveFile(Stage primaryStage, GameEngine gameEngine) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Game File");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Sokoban save file", "*.skb"));
        File saveFile = fileChooser.showSaveDialog(primaryStage);

        PrintWriter outFile = null;
        try {
            outFile = new PrintWriter(saveFile);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        assert outFile != null;
        outFile.println("MapSetName: " + GameEngine.MAP_SET_NAME);

        Level curLevel = gameEngine.getCurrentLevel().clone();

        saveCurLevel(outFile, curLevel);
        saveSubsequentLevels(outFile, curLevel, gameEngine.getLevelManager());

        outFile.close();
    }

    // Save rest of the levels in LevelManager to file
    private void saveSubsequentLevels(PrintWriter outFile, Level curLevel, LevelManager levelManager) {

        while (levelManager.getNextLevelFrom(curLevel) != null) {
            curLevel = levelManager.getNextLevelFrom(curLevel);

            outFile.println("LevelName: " + curLevel.getName());
            Iterator<GameObject> levelIterator = curLevel.iterator();
            GameGrid gameGrid = curLevel.getObjectsGrid();

            int i = 0;
            while (levelIterator.hasNext()) {
                int col = i % gameGrid.ROWS;
                int row = i / gameGrid.ROWS;

                if (col == 0 && row > 0)
                    outFile.println();

                outFile.print(levelIterator.next().getSymbol());

                i++;
            }
            outFile.println();
            outFile.println();
        }

        outFile.close();
    }

    // Save current level to file
    private void saveCurLevel(PrintWriter outFile, Level curLevel) {

        outFile.println("LevelName: " + curLevel.getName());
        Iterator<GameObject> levelIterator = curLevel.iterator();
        GameGrid gameGrid = curLevel.getObjectsGrid();

        int i = 0;
        while (levelIterator.hasNext()) {
            int col = i % gameGrid.ROWS;
            int row = i / gameGrid.ROWS;
            if (col == 0 && row > 0)
                outFile.println();

            outFile.print(levelIterator.next().getSymbol());
            i++;
        }
        outFile.println();
        outFile.println();
    }
}
