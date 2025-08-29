package main.com.ae2dms.Controller;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import main.com.ae2dms.Manager.FileManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;

/**
 * Controller of menu page that handles event on the menu page.
 * <p>Has handler of buttons on menu page like "New Game", "Load Game", and "Quit.</p>
 * <p>Loads game pane.</p>
 * <p>Menu page is switched back when the game is complete and the user closes the high
 * score board.</p>
 */
public class MenuPageController extends Controller {
    @FXML ImageView backgroundLeft;
    @FXML ImageView backgroundRight;
    private FileManager fileManager;

    /**
     * Initialize menu page controller.
     * <p>Initialize menu page controller when loading menuPage.fxml,
     * including background image, and sizes.</p>
     */
    @FXML
    public void initialize() {
        this.fileManager = new FileManager();

        Image imageLeft = new Image(Objects.requireNonNull(getClass().getClassLoader().getResource("img/background/sokoban1.png")).toExternalForm());
        Image imageRight = new Image(Objects.requireNonNull(getClass().getClassLoader().getResource("img/background/sokoban2.png")).toExternalForm());

        backgroundLeft.setFitWidth(400);
        backgroundRight.setFitWidth(400);

        backgroundLeft.setImage(imageLeft);
        backgroundRight.setImage(imageRight);
    }

    /**
     * Event handler which when user clicks "New Game", it loads new game.
     * <p>It passes null as argument to {@code loadGamePane} to indicate loading default game</p>
     */
    @FXML
    public void onClickNewGame() {
        try {
            loadGamePane(null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Fire file chooser to allow user to choose game file to initialize game
     * <p>If the user close the file chooser window, it will do nothing.
     * This uses {@code loadFile} from {@code FileManager}.</p>
     */
    @FXML
    public void onClickLoadGame() {
        File loadFile = fileManager.loadFile(primaryStage);
        if (loadFile == null) { // If the user didn't choose a file, do nothing
            return;
        }

        try {
            loadGamePane(loadFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Quit game when user clicks "Quit".
     * <p>It simply calls {@code System.exit} to exit program.</p>
     */
    @FXML
    public void onClickQuit() {
        System.exit(0);
    }

    // Load game pane to stage
    private void loadGamePane(File loadFile) throws IOException {
        sceneManager.activateScene("gamePane");
        GamePaneController gameController = (GamePaneController) sceneManager.getCurrentController();

        if (loadFile != null)
            gameController.initializeGame(new FileInputStream(loadFile));
        else
            gameController.loadDefaultSaveFile();

    }

}
