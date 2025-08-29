package main.com.ae2dms.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import main.com.ae2dms.Manager.FileManager;

import java.io.*;

/**
 * Subclass of {@link Controller} that primarily shows score board to user.
 * <p>Loaded when the game is finished to show to the user the high score board.</p>
 */
public class DialogController extends Controller {
    @FXML Label num1moveCount;
    @FXML Label num2moveCount;
    @FXML Label num3moveCount;
    private FileManager fileManager;
    /**
     * Initialize dialog controller.
     * <p>When dialog.fxml is loaded, the controller
     * will be initialized.</p>
     * <p>The initialize method initializes the {@code FileManager}.</p>
     */
    @FXML
    public void initialize() {
        this.fileManager = new FileManager();
    }

    /**
     * Show score board.
     * <p>load scores from file by calling {@code loadScoresFile}, read
     * it through {@code loadScores}. Then displays on the dialog in
     * the order of least moves on the top, second least ranks 2nd and
     * the most moves one at the bottom</p>
     */
    public void showScores() {
        InputStream scoreFileIn = fileManager.loadScoresFile("score/scores.txt");
        try {
            loadScores(scoreFileIn);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read scores from stream and display to the dialog Labels
    private void loadScores(InputStream scoreFileIn) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(scoreFileIn));

        String score1 = reader.readLine();
        String score2 = reader.readLine();
        String score3 = reader.readLine();

        if (score1 == null)
            return;

        num1moveCount.setText(score1.trim());

        if (score2 == null)
            return;

        num2moveCount.setText(score2.trim());

        if (score3 == null)
            return;

        num3moveCount.setText(score3.trim());

    }
}
