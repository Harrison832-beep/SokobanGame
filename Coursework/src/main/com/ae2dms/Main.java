package main.com.ae2dms;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import javafx.scene.Scene;
import javafx.stage.Stage;
import main.com.ae2dms.GameEngine.GameEngine;
import main.com.ae2dms.Manager.SceneManager;
import main.com.ae2dms.Controller.Controller;

import java.io.IOException;

/**
 * Main class that starts the program.
 * <p>This class needs to be called in order to start the application,
 * all scenes necessary in the game are added when it runs.</p>
 */
public class Main extends Application {
    private Stage primaryStage;
    private SceneManager sceneManager;

    /**
     * Start the program.
     * @param args List of command line arguments.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Start the game by adding necessary scenes to start
     * <p>Menu page is the first scene to start the game.</p>
     * @param primaryStage Initial state of the game window
     */
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.sceneManager = new SceneManager(primaryStage);

        try {
            addScene("menuPage", 800, 400);
            addScene("gamePane", 600, 700);
            addScene("dialog", 350, 150);
        } catch (IOException e) {
            e.printStackTrace();
        }

        sceneManager.activateScene("menuPage");
        primaryStage.setTitle(GameEngine.GAME_NAME);
        primaryStage.show();
    }

    // Add scene to scene manager
    private void addScene(String name, int width, int height) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(name + ".fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, width, height);

        Controller controller = loader.getController();
        controller.setPrimaryStage(primaryStage);
        controller.setSceneManager(sceneManager);

        sceneManager.addScene(name, scene);
        sceneManager.addController(name, controller);
    }


}
