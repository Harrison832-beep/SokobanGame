package main.com.ae2dms.GameEngine;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Subclass of {@link Logger} that logs messages.
 */
public class GameLogger extends Logger {
    private static final Logger logger = Logger.getLogger("GameLogger");
    private final DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private final Calendar calendar = Calendar.getInstance();

    /**
     * Create a mew game logger object.
     * @throws IOException when getting file.
     */
    public GameLogger() throws IOException {
        super("com.aes2dms.sokoban", null);

        File directory = new File(System.getProperty("user.dir") + "/" + "logs");
        directory.mkdirs();

        FileHandler fh = new FileHandler(directory + "/" + GameEngine.GAME_NAME + ".log");
        logger.addHandler(fh);
        SimpleFormatter formatter = new SimpleFormatter();
        fh.setFormatter(formatter);
    }

    // Create formatted message with given message
    private String createFormattedMessage(String message) {
        return dateFormat.format(calendar.getTime()) + " -- " + message;
    }

    /**
     * Log info message through logger.
     * <p>Use private method {@code createFormattedMessage} to show the
     * message through the logger.</p>
     * @param message message to show.
     */
    @Override
    public void info(String message) {
        logger.info(createFormattedMessage(message));
    }

    /**
     * Log warning message.
     * <p>Use super class logger to show warning message formatted
     * by private method {@code createFormattedMessage}</p>
     * @param message message to show
     */
    @Override
    public void warning(String message) {
        logger.warning(createFormattedMessage(message));
    }

    /**
     * Log severe message.
     * <p>Use super class logger to show severe message formatted
     * by private method {@code createFormattedMessage}.</p>
     * @param message message to show
     */
    @Override
    public void severe(String message) {
        logger.severe(createFormattedMessage(message));
    }
}
