package main.com.ae2dms.Controller;

import javafx.stage.Stage;
import main.com.ae2dms.Manager.SceneManager;

/**
 * Abstract class that contains basic behaviors and attributes of a controller.
 */
public abstract class Controller {
    /**
     * primary stage when the program launches
     */
    protected Stage primaryStage;
    /**
     * Scene manager that manages scene switches
     */
    protected SceneManager sceneManager;

    /**
     * Allow Controller to control the stage of the game.
     * <p>Every controller holds a field primaryStage which
     * allows them to take control of the primary
     * stage passed from {@code Main} at the start of the
     * program</p>
     * <p>This method simply sets the field to the primaryStage object</p>
     * @param primaryStage Stage of JavaFX
     */
    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /**
     * Allow controller to call {@code SceneManager} to switch scene
     * <p>This method is called immediately after the controller is initialized
     * when loading FXML</p>
     * <p>Each controller is paired with a scene and is
     * stored and manager by {@code SceneManager}, this method allows controller
     * to switch to another scene at a certain point</p>
     * @param manager A {@code SceneManager} object
     */
    public void setSceneManager(SceneManager manager) {
        this.sceneManager = manager;
    }
}
