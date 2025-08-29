package main.com.ae2dms.Controller;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.com.ae2dms.Level.Level;
import main.com.ae2dms.Manager.FileManager;
import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.Memory.GameMemory;
import main.com.ae2dms.Graphic.GraphicGrid;

import java.io.*;
import java.util.Objects;

/**
 * Controller that handles events and looks of the game pane.
 * <p>When the game is completed, it will load the dialog scene, and
 * when the dialog stage is closed, it loads the menu page again.</p>
 * <p>Handles user interactions with the game.</p>
 */
public class GamePaneController extends Controller {
    @FXML MenuItem nextLevel;
    @FXML MenuItem previousLevel;
    @FXML GridPane gridPane;

    private GridPane gameGridPane;
    private GameEngine gameEngine;
    private GameMemory gameMemory;
    private MediaPlayer mediaPlayer;
    private boolean isMusicOn = false;
    private FileManager fileManager;
    private GraphicGrid graphicGrid;

    /**
     * Initialize {@code GamePaneController}
     * <p>When gamePane.fxml is loaded, this method will be
     * called automatically to initialize game pane controller</p>
     * <p>During the initialization, this method adds to the grid pane
     * the game grid which contains all {@code GameObject}.</p>
     */
    @FXML
    public void initialize() {
        this.gameMemory = new GameMemory();
        this.gameGridPane = new GridPane();
        this.gridPane.add(gameGridPane, 0, 2);

        this.nextLevel.setDisable(false);
        this.previousLevel.setDisable(false);

        Media audio = new Media(Objects.requireNonNull(getClass().getClassLoader().getResource("music/puzzle_theme.wav")).toExternalForm());
        this.mediaPlayer = new MediaPlayer(audio);

        this.fileManager = new FileManager();
        this.graphicGrid = new GraphicGrid();
    }

    /**
     * Save current game state as file when user clicks the "Save Game" button,
     * so that the user can choose to load the saved game next time.
     * <p>Use method {@code saveFile} from {@code FileManager} to save file
     * passing in the primaryStage for displaying file chooser,
     * and the gameEngine to save subsequent levels</p>
     */
    @FXML
    public void onClickSaveGame() {
        fileManager.saveFile(primaryStage, gameEngine);
    }

    /**
     * Pops up a window asking user to load a game file when user clicks the "Load Game" button
     * <p>This method uses method {@code loadFile} from {@code FileManager},
     * if the loading is successful, the game will be initialized using
     * the loaded game file.</p>
     * Catch error if {@code loadFile} throws one
     */
    @FXML
    public void onClickLoadGame() {
        try {
            File saveFile = fileManager.loadFile(primaryStage);

            if (saveFile != null) {
                if (GameEngine.isDebugActive()) {
                    gameEngine.getLogger().info("Loading save file: " + saveFile.getName());
                }
                initializeGame(new FileInputStream(saveFile));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Terminate game when the user clicks the button "Exit"
     * <p>This method simply terminates the program by calling {@code System.exit)}</p>
     */
    @FXML
    public void onClickExit() {
        System.exit(0);
    }

    /**
     * Restore game to the last game state when user clicks button "Undo"
     * <p>Every time when the user makes a move, the game saves that state of the game
     * which is a {@code Level} object, in a stack in {@code GameMemory}. And when the
     * user undo the game, {@code GameMemory} pops a state from the stack and restore it</p>
     */
    @FXML
    public void onClickUndo() {
        Level level = gameMemory.popState();
        if (level == null)
            return;
        gameEngine.setCurrentLevel(level);

        reloadGrid();
    }

    /**
     * Load background music to the game when user clicks "Toggle Music"
     * <p>An audio file is initialized along with a {@code MediaPlayer}.</p>
     * <p>When this method is called, it checks if the music is already on, if it's
     * true, it stops the music, otherwise, it turns it on.</p>
     */
    @FXML
    public void onClickToggleMusic() {
        if (isMusicOn)
            mediaPlayer.stop();
        else
            mediaPlayer.play();

        isMusicOn = !isMusicOn;
    }

    /**
     * Activate or deactivate debug mode in {@code GameEngine}
     * when the user clicks the button "Toggle Debug"
     * <p>When the debug mode is toggled, the grid is reloaded by calling method
     * {@code reloadGrid}</p>
     */
    @FXML
    public void onClickToggleDebug() {
        gameEngine.toggleDebug();
        reloadGrid();
    }

    /**
     * Reset the game state to initial state of the current level
     * when the user clicks "Reset Level"
     * <p>This involves call to the method {@code resetCurrentLevel} in {@code GameEngine},
     * which grabs another copy of the level object from {@code LevelManager} and refresh
     * the game</p>
     */
    @FXML
    public void onClickResetLevel() {
        gameEngine.resetCurrentLevel();
        reloadGrid();
    }

    /**
     * Load previous level when clicks "Previous Level".
     * <p>Call method {@code loadPreLevel} from {@code GameEngine} and reload grid.
     * Nothing will change if current level is the first level, i.e. no previous level</p>
     */
    @FXML
    public void onClickPreviousLevel() {
        gameEngine.loadPreLevel();
        reloadGrid();
    }

    /**
     * Load next level when click "Next Level".
     * <p>Similar to {@code onClickPreviousLevel}, loads the next level,
     * but if the current level is the final level. The game will be recognized as complete
     * when the user makes another move.</p>
     */
    @FXML
    public void onClickNextLevel() {
        gameEngine.loadNextLevel();
        reloadGrid();
    }

    /**
     * Use an alert message to show the developer information to player
     * when user clicks on "About This Game".
     * <p>Crates a new alert window with developer's information to the user.
     * The alert window pauses the program, it only continues after the user close
     * the alert window</p>
     */
    @FXML
    public void onClickShowAbout() {
        String title = "About this game";
        String message = "Game created by XXX (Maintained by Qicheng CHEN)\n";

        newAlert(title, message);
    }

    /**
     * Change game theme to forest when click "Forest".
     * <p>Uses method {@code setForestTheme} in {@code GraphicGridManager} to
     * change game theme to forest, then reload the game in order to show the effect</p>
     */
    @FXML
    public void onClickThemeForest() {
        graphicGrid.setForestTheme();
        reloadGrid();
    }

    /**
     * Change game theme to construction site when click "Construction Site".
     * <p>Similar to {@code onClickThemeForest}, uses method in {@code GraphicGridManager}
     * to change game theme to construction site then reload game grid.</p>
     */
    @FXML
    public void onClickThemeConstruction() {
        graphicGrid.setConstructionSiteTheme();
        reloadGrid();
    }

    /**
     * Load default game maps.
     * <p>Load sample game file in "level/SampleGame.skb" by default,
     * and initialize the game.</p>
     * <p>SampleGame.skb contains string representation of the
     * game map.</p>
     */
    public void loadDefaultSaveFile() {
        InputStream in = getClass().getClassLoader().getResourceAsStream("level/SampleGame.skb");
        initializeGame(in);
    }

    /**
     * Initialize game with input stream. (game map string).
     * <p>Also initializes the {@code GameEngine} and set up
     * event handler. Reload grid when it's ready to display.</p>
     * @param input An {@code InputStream} object, which is the string
     *              representation of game map
     */
    public void initializeGame(InputStream input) {
        GameEngine.initializeGameEngine(input);
        gameEngine = GameEngine.getInstance();
        setEventFilter();
        reloadGrid();
    }

    // Add keeper's motion icon to the grid
    private void addMotion(KeyCode code) {
        Level currentLevel = gameEngine.getCurrentLevel();
        graphicGrid.loadMotionImage(gameGridPane, currentLevel.getKeeperPosition(), code);
    }

    // Refresh and update game grid, now is all game objects
    private void reloadGrid() {
        Level currentLevel = gameEngine.getCurrentLevel();

        graphicGrid.loadGraphicGrid(gameGridPane, currentLevel, null);
    }

    // Reload grid with keycode
    // Use thread to try to load the moving keeper icon
    private void reloadGrid(KeyCode code) {
        Level currentLevel = gameEngine.getCurrentLevel();

        addMotion(code);

        Task<Void> sleeper = new Task<>() {
            @Override
            protected Void call() {
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return null;
            }
        };
        sleeper.setOnSucceeded(event -> graphicGrid.loadGraphicGrid(gameGridPane, currentLevel, code));
        new Thread(sleeper).start();

    }

    // Show user Game over and the user's steps taken and game maps' name
    private void showVictoryMessage() {
        String dialogTitle = "Game Over!";
        String dialogMessage = "You completed " + GameEngine.MAP_SET_NAME + " in " + gameEngine.getMovesCount() + " moves!\n";

        newAlert(dialogTitle, dialogMessage);
        newDialog(dialogTitle);

    }

    // Pop up a new window displaying victory message and pop up score board
    private void newDialog(String dialogTitle) {
        final Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(primaryStage);
        dialog.setResizable(false);
        dialog.setTitle(dialogTitle);
        sceneManager.activateScene("dialog");

        dialog.setScene(sceneManager.getCurrentScene());
        dialog.setOnHiding(windowEvent -> loadMenuPage());

        ((DialogController)sceneManager.getCurrentController()).showScores();
        dialog.show();
    }

    // Load menu page
    private void loadMenuPage() {
        sceneManager.activateScene("menuPage");
    }

    // Show alert window
    private void newAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Add event filter to handle key press event so that user can move
    private void setEventFilter() {
        primaryStage.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.BACK_SPACE) {
                onClickUndo();
            } else {
                saveState();
                gameEngine.handleKey(event.getCode());
                // System.out.println(gameEngine.getCurrentLevel().getObjectsGrid());
                if (gameEngine.isGameComplete()) {
                    saveScore(gameEngine.getMovesCount());
                    showVictoryMessage();
                } else {
                    reloadGrid(event.getCode());
                }
            }
        });
    }

    private void saveScore(int movesCount) {
        try {
            fileManager.saveScore(movesCount);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save current game level state to memory
    private void saveState() {
        Level currentLevel = gameEngine.getCurrentLevel();
        gameMemory.pushState(currentLevel);
    }
}
