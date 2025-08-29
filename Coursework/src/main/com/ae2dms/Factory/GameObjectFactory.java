package main.com.ae2dms.Factory;

import main.com.ae2dms.GameObject.*;

/**
 * Factory that creates game objects with given object symbol.
 * <p>Construct corresponding game object with input symbol</p>
 */
public class GameObjectFactory {
    /**
     * Get game object by its symbol.
     * <p>Instantiates corresponding {@code GameObject} according to symbol,
     * if the symbol is not found, it throws {@code IllegalArgumentException}.</p>
     * @param symbol char that represents the game object.
     * @return corresponding game object
     * @throws IllegalArgumentException if the symbol does not represent any game object in the game
     */
    public GameObject getGameObject(char symbol) {

        switch (symbol) {
            case 'W' -> {
                return new Wall();
            }

            case 'D' -> {
                return new Diamond();
            }

            case ' ' -> {
                return new Floor();
            }

            case 'S' -> {
                return new Keeper(false);
            }

            case 'C' -> {
                return new Crate(false);
            }

            case 'O' -> {
                return new Crate(true);
            }

            default -> throw new IllegalArgumentException("Game object isn't recognized");

        }
    }
}
