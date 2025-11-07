package com.cm6123.monopoly.app;

import com.cm6123.monopoly.Board.Board;
import com.cm6123.monopoly.Space.Space;
import com.cm6123.monopoly.game.Game;
import com.cm6123.monopoly.Players.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class represents the main application for the Monopoly game.
 * It provides methods to start the game, load the board configuration, and list available configuration files.
 */
public final class Application {
    /**
     * Create a logger for the class.
     */
    private static Logger logger = LoggerFactory.getLogger(Application.class);

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private Application() {
    }

    /**
     * Main entry point. If args provided, result is displayed and program exists. Otherwise, user is prompted for
     * input.
     *
     * @param args command line args.
     */
    public static void main(final String[] args) {

        logger.info("Application Started with args:{}", String.join(",", args));

        System.out.println("Hello. Welcome to Monopoly.");

        System.out.println();

        int numSpaces = Player.validIntegerInput("Enter the number of board spaces (10-50): ", 10, 50);
        Space[] board = Board.generateBoard(numSpaces);

        int numPlayers = Player.validIntegerInput("Enter the number of players (2-10): ", 2, 10);

        System.out.println();
        System.out.println("The game will have " + numPlayers + " players.");

        System.out.println();
        int numRounds = Player.validIntegerInput("Enter the number of rounds: ", 1, Integer.MAX_VALUE);

        Game game = new Game(board, numPlayers, numRounds);
        game.playRound();

        System.out.println("Goodbye. Thank you for playing Monopoly.");

        logger.info("Application closing");
    }
}
