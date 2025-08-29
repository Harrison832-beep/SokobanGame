package main.com.ae2dms.Memory;

import main.com.ae2dms.Level.Level;

import java.util.Stack;

/**
 * Saves state of the game each time the user moves the keeper.
 * <p>Use a stack to store game states. When the user moves the keeper
 * on the game board, the state is saved to the stack.
 * When the user clicks button "Undo", it pops a state and restore.</p>
 */
public class GameMemory {
    private final Stack<Level> states;

    /**
     * Create a new game memory object, initialize the memory stack.
     */
    public GameMemory() {
        this.states = new Stack<>();
    }

    /**
     * Push a game state to the stack.
     * <p>Every time the player presses a key that causes the keeper to move,
     * the game memory saves a copy of that state and continue.</p>
     * @param level level that contains the state of game.
     */
    public void pushState(Level level) {
        states.push(level.clone());
    }

    /**
     * Remove and return the latest added game state.
     * <p>If the stack is empty, it returns null.</p>
     * @return latest added {@code Level} object, null if the memory stack is empty.
     */
    public Level popState() {
        if (states.empty())
            return null;
        return states.pop();
    }

}
