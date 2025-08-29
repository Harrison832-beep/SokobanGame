package main.com.ae2dms.Manager;

import javafx.scene.Scene;
import javafx.stage.Stage;
import main.com.ae2dms.Controller.Controller;
import main.com.ae2dms.Main;

import java.util.HashMap;

/**
 * Manage different scenes and their corresponding controllers.
 * <p>Each scene can use this class to load to the {@code primaryStage}
 * a scene. Except scene for dialog, because the dialog appears in a
 * stage owned by the {@code primaryStage}.</p>
 * <p>All scenes are added when the program starts in {@link Main}</p>
 */
public class SceneManager {
    private final HashMap<String, Scene> scenes;
    private final HashMap<String, Controller> controllers;
    private Scene currentScene;
    private Controller currentController;
    private final Stage primaryStage;

    /**
     * Create a new scene manager object.
     * <p>Initialize primary stage, and two hash maps that store corresponding
     * scenes and controllers.</p>
     * @param primaryStage initial {@code Stage} object when program is launched.
     */
    public SceneManager(Stage primaryStage) {
        this.scenes = new HashMap<>();
        this.primaryStage = primaryStage;
        this.controllers = new HashMap<>();
    }

    /**
     * Add a new scene to the scene manager.
     * <p>There is another hash map working as parallel hash map in the scene manager
     * which stores the controller of the scene. Which means the same name can access
     * the corresponding controller from the controller hash map.</p>
     * @param name name associated with the scene in the hash map (key).
     * @param scene scene associated with the name (value).
     */
    public void addScene(String name, Scene scene) {
        scenes.put(name, scene);
    }

    /**
     * Add a new controller to the scene manager.
     * <p>There is another hash map working as parallel hash map in the scene manager
     * which stores the scene under control. Which means the same name can access
     * the corresponding scene from the scene hash map.</p>
     * @param name name associated with the controller in the hash map (key).
     * @param controller controller associated with the name (value).
     */
    public void addController(String name, Controller controller) {
        controllers.put(name, controller);
    }

    /**
     * Get the controller of the current scene.
     * <p>The scene manager can only activate scene but not controller, however,
     * the controller will be activated as the scene is activated, the activated
     * scene will be the current scene, this method gets the controller of the activated
     * scene.</p>
     * @return controller of the current scene.
     */
    public Controller getCurrentController() {
        return currentController;
    }

    /**
     * Get current scene.
     * @return current {@code Scene}
     */
    public Scene getCurrentScene() {
        return currentScene;
    }

    /**
     * Activate scene associate with the given name.
     * <p>When the scene is activated, its controller will also be activated.</p>
     * @param name name associate with the scene, also the controller.
     */
    public void activateScene(String name) {
        setCurrentScene(scenes.get(name));
        setCurrentController(controllers.get(name));

        if (!name.equalsIgnoreCase("dialog"))
            primaryStage.setScene(currentScene);
    }

    // Set current controller to a given controller.
    private void setCurrentController(Controller controller) {
        this.currentController = controller;
    }

    // Set current scene to a given scene.
    private void setCurrentScene(Scene currentScene) {
        this.currentScene = currentScene;
    }


}
