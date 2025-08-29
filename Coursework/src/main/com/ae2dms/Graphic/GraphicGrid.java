package main.com.ae2dms.Graphic;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import main.com.ae2dms.Level.Level;
import main.com.ae2dms.Level.GameGrid;
import main.com.ae2dms.GameObject.GameObject;
import main.com.ae2dms.GameObject.Keeper;

import java.awt.*;
import java.util.Iterator;
import java.util.Objects;

/**
 * Create icons and add to the game pane to show to the user.
 * <p>Holds different images as fields, in charge of loading
 * images to the game pane, which is what the user directly see.</p>
 * <p>{@code GraphicGrid} also has operation to change theme of the game,
 * which is changing all the images when the user clicks a button
 * in menu "Theme".</p>
 */
public class GraphicGrid {
    private Image wallIcon;
    private Image floorIcon;
    private Image crateIcon;
    private Image diamondIcon;
    private Image crateOnDiamondIcon;

    private Image keeperLeftIcon;
    private Image keeperRightIcon;
    private Image keeperRightMoveIcon;
    private Image keeperDownIcon;
    private Image keeperDownMoveIcon;
    private Image keeperUpIcon;
    private Image keeperUpMoveIcon;
    private Image keeperLeftMoveIcon;

    private Image defaultIcon;

    /**
     * Create a graphic grid manager object, load default theme, the forest theme.
     */
    public GraphicGrid() {
        setForestTheme();
    }

    /**
     * Load icons to game board.
     * <p>First clear the game board, then add icons according to {@code GameObject}
     * on the game board.</p>
     * <p>It will add floor to every grid then add other object on top of the floor icon,
     * this is a way to resolve the white background of the non-square icons like keeper.
     * Also a way to resolve the problem which is when the keeper moves onto some game object,
     * the game object disappears.</p>
     * <p>Different keeper direction icon is loaded according to the key pressed. Using
     * {@code addDirectionIcon}.</p>
     * @param gameGridPane {@code GridPane} that stores the game board.
     * @param level current {@code Level} of the game
     * @param code {@code KeyCode} represents key pressed on the keyboard
     */
    public void loadGraphicGrid(GridPane gameGridPane, Level level, KeyCode code) {
        GameGrid currentGrid = level.getObjectsGrid();
        Iterator<GameObject> levelIterator = level.iterator();

        gameGridPane.getChildren().clear();

        int i = 0;
        while (levelIterator.hasNext()) {
            int col = i % currentGrid.ROWS;
            int row = i / currentGrid.ROWS;
            GameObject object = levelIterator.next();

            addIcon(gameGridPane, floorIcon, col, row);


            switch (object.getSymbol()) {
                case GameObject.CRATE -> addIcon(gameGridPane, crateIcon, col, row);
                case GameObject.DIAMOND -> addIcon(gameGridPane, diamondIcon, col, row);
                case GameObject.CRATE_ON_DIAMOND -> addIcon(gameGridPane, crateOnDiamondIcon, col, row);
                case GameObject.KEEPER -> {
                    if (((Keeper)object).isOnDiamond()) {
                        addIcon(gameGridPane, diamondIcon, col, row);
                    }

                    addDirectionIcon(gameGridPane, code, col, row);
                }

                case GameObject.WALL -> addIcon(gameGridPane, wallIcon, col, row);

            }

            i++;
        }

        gameGridPane.setHgap(-1);
        gameGridPane.setVgap(-1);
        gameGridPane.autosize();
    }

    /**
     * Load motion image when keeper moves.
     * <p>When the user press a key that moves the keeper, it immediately load a
     * keeper moving icon.</p>
     * @param gameGridPane {@code GridPane} that stores the game board.
     * @param keeperPoint point that represents the keeper's current position.
     * @param code {@code KeyCode} represents key pressed on the keyboard.
     */
    public void loadMotionImage(GridPane gameGridPane, Point keeperPoint, KeyCode code) {

        addMoveIcon(gameGridPane, code, keeperPoint.x, keeperPoint.y);

        gameGridPane.setHgap(-1);
        gameGridPane.setVgap(-1);
        gameGridPane.autosize();
    }

    // Add icon to the game grid pane
    private void addIcon(GridPane gameGridPane, Image icon, int col, int row) {
        ImageView imageView = new ImageView();
        int squareSize = 30;
        imageView.setFitHeight(squareSize);
        imageView.setFitWidth(squareSize);

        imageView.setImage(icon);
        gameGridPane.add(imageView, col, row);
    }

    // Add keeper's directional icon to game grid pane
    private void addDirectionIcon(GridPane gameGridPane, KeyCode code, int col, int row) {
        if (code == null) {
            addIcon(gameGridPane, keeperDownIcon, col, row);
            return;
        }
        switch (code) {
            case UP -> addIcon(gameGridPane, keeperUpIcon, col, row);

            case LEFT -> addIcon(gameGridPane, keeperLeftIcon, col, row);

            case RIGHT -> addIcon(gameGridPane, keeperRightIcon, col, row);

            default -> addIcon(gameGridPane, keeperDownIcon, col, row);

        }
    }

    // Add keeper's moving icon to the game grid pane.
    private void addMoveIcon(GridPane gameGridPane, KeyCode code, int col, int row) {
        switch (code) {
            case UP -> addIcon(gameGridPane, keeperUpMoveIcon, col, row);

            case DOWN -> addIcon(gameGridPane, keeperDownMoveIcon, col, row);

            case LEFT -> addIcon(gameGridPane, keeperLeftMoveIcon, col, row);

            case RIGHT -> addIcon(gameGridPane, keeperRightMoveIcon, col, row);

            default -> addIcon(gameGridPane, keeperDownIcon, col, row);
        }
    }

    // Create icon image with given path
    private Image createIcon(String path) {
        return new Image(Objects.requireNonNull(getClass().getClassLoader().getResource(path)).toExternalForm());
    }

    /**
     * Load icons of forest theme to the game grid pane.
     * <p>Use private method {@code setTheme} to change all icons that
     * represent different game objects. Different themes are stored in different
     * folder, so this method simply specifies folder to the {@code setTheme} method
     * to load icons.</p>
     */
    public void setForestTheme() {
        String folderPath = "img/sokoban2/";
        setTheme(folderPath);
    }

    /**
     * Load icons of construction theme to the game grid pane.
     * <p>Use private method {@code setTheme} to change all icons that
     * represent different game objects. Different themes are stored in different
     * folder, so this method simply specifies folder to the {@code setTheme} method
     * to load icons.</p>
     */
    public void setConstructionSiteTheme() {
        String folderPath = "img/sokoban1/";
        setTheme(folderPath);
    }

    // Change all icons and load new ones according to given path.
    private void setTheme(String folderPath) {
        this.wallIcon = createIcon(folderPath + "wall.png");
        this.floorIcon = createIcon(folderPath + "floor.png");
        this.crateIcon = createIcon(folderPath + "crate.png");
        this.diamondIcon = createIcon(folderPath + "diamond.png");
        this.crateOnDiamondIcon = createIcon(folderPath + "crate_on_diamond.png");


        this.keeperLeftIcon = createIcon(folderPath + "left.png");
        this.keeperLeftMoveIcon = createIcon(folderPath + "left_move.png");
        this.keeperRightIcon = createIcon(folderPath + "right.png");
        this.keeperRightMoveIcon = createIcon(folderPath + "right_move.png");
        this.keeperDownIcon = createIcon(folderPath + "down.png");
        this.keeperDownMoveIcon = createIcon(folderPath + "down_move.png");
        this.keeperUpIcon = createIcon(folderPath + "up.png");
        this.keeperUpMoveIcon = createIcon(folderPath + "up_move.png");

        this.defaultIcon = createIcon(folderPath + "default.png");
    }
}
