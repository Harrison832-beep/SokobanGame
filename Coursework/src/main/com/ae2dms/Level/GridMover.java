package main.com.ae2dms.Level;

import main.com.ae2dms.GameObject.*;

import java.awt.*;

/**
 * Moves game grid in {@link Level}.
 * <p>Each {@code GridMover} object is associated with a {@code Level} object.
 * Takes argument a {@code Level} object and gets all its two {@link GameGrid} objects.
 * All operation related to moving game objects are inside this class.</p>
 */
public class GridMover {
    private final GameGrid gameGrid;
    private final GameGrid diamondGrid;

    /**
     * Construct new GridMover object which moves objects on {@code GameGrid} object.
     * <p>Take a {@code Level} object that hold two game grids,
     * one contains only diamonds, the other contains all other.</p>
     * @param level {@code Level} object that has diamonds grid and objects grid.
     */
    public GridMover(Level level) {
        this.gameGrid = level.getObjectsGrid();
        this.diamondGrid = level.getDiamondsGrid();
    }

    /**
     * Move keeper or crate with delta (dx, dy).
     *
     * <p>Usually called to move keeper first, if target object is a Crate,
     * push the crate with the this method again, then move the keeper. Otherwise,
     * move either onto a diamond or floor. Cannot move to a wall.</p>
     * <p>If this method is called to move a crate, the crate cannot move to push
     * another crate.</p>
     * @param srcPoint source position of the moving object.
     * @param delta Direction (dx, dy), either UP, DOWN, LEFT, or RIGHT.
     * @return If the move is successful.
     */
    public boolean moveObject(Point srcPoint, Point delta) {
        MovableObject object = (MovableObject) gameGrid.getGameObjectAt(srcPoint);

        Point targetPoint = translatePoint(srcPoint, delta);
        GameObject targetObject = gameGrid.getGameObjectAt(targetPoint);
        Diamond diamond = (Diamond) diamondGrid.getGameObjectAt(targetPoint);

        switch (targetObject.getSymbol()) {
            case GameObject.FLOOR -> {
                if (diamond != null) // If there is a diamond on the floor, move to diamond
                    return moveToDiamond(srcPoint, targetPoint);

                return moveToFloor(srcPoint, targetPoint);
            }

            case GameObject.CRATE -> {
                if (object.getSymbol() == GameObject.CRATE || object.getSymbol() == GameObject.CRATE_ON_DIAMOND)
                    return false;
                if (moveObject(targetPoint, delta))
                    return moveObject(srcPoint, delta);
            }

            case GameObject.CRATE_ON_DIAMOND -> {
                if (object.getSymbol() == GameObject.CRATE || object.getSymbol() == GameObject.CRATE_ON_DIAMOND)
                    return false;
                if (moveObject(targetPoint, delta))
                    return moveObject(srcPoint, delta);
            }
        }

        return false;
    }


    // Keeper or crate moves to Floor
    private boolean moveToFloor(Point objectPoint, Point floorPoint) {
        MovableObject object = (MovableObject) gameGrid.getGameObjectAt(objectPoint);
        Floor floor = (Floor) gameGrid.getGameObjectAt(floorPoint);

        if (object.isOnDiamond())
            object.setOnDiamond(false);

        gameGrid.swapPosition(object, objectPoint, floor, floorPoint);
        return true;
    }

    // An object moves onto diamond
    // The object at the target location is actually a floor
    private boolean moveToDiamond(Point objectPoint, Point diamondPoint) {
        MovableObject object = (MovableObject) gameGrid.getGameObjectAt(objectPoint);
        GameObject floor = gameGrid.getGameObjectAt(diamondPoint);

        gameGrid.swapPosition(object, objectPoint, floor, diamondPoint);
        object.setOnDiamond(true);
        return true;
    }


     // Take target's current location and its intended move
     // get a new point representing the object's new location
    private Point translatePoint(Point sourceLocation, Point delta) {
        Point translatedPoint = new Point(sourceLocation);
        translatedPoint.translate((int) delta.getX(), (int) delta.getY());
        return translatedPoint;
    }
}
