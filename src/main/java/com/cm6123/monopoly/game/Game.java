package com.cm6123.monopoly.game;

import com.cm6123.monopoly.dice.Dice;
import com.cm6123.monopoly.Players.Player;
import com.cm6123.monopoly.Space.Space;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents a Game in the Monopoly game.
 * Each game has a board, a list of players, a dice, and a number of rounds.
 */
public class Game {
    /**.
     * The board of the game
     */
    private final Space[] board;
    /**.
     * The players in the game
     */
    private final Player[] players;
    /**.
     * The current player in the game
     */
    private int currentPlayer = 0;
    /**.
     * The number of rounds in the game
     */
    private int numRounds;
    /**.
     * The current round in the game
     */
    private int round = 0;
    /**.
     * The current round in the game
     */
    private int currentRound = 0;


    /**.
     * The dice used in the game
     */
    private Dice dice = new Dice(6);
    /**
     * Returns the index of the current player in the game.
     *
     * @return The index of the current player
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
    /**
     * Returns the board of the game.
     *
     * Subclasses that override this method should call super.getBoard() to ensure the base board is returned,
     * and then add any additional behavior specific to the subclass.
     *
     * @return The board of the game
     */
    public Space[] getBoard() {
        return board;
    }
    /**
     * Returns the players in the game.
     *
     * Subclasses that override this method should call super.getPlayers() to ensure the base players are returned,
     * and then add any additional behavior specific to the subclass.
     *
     * @return The players in the game
     */
    public Player[] getPlayers() {
        return this.players;
    }
    /**
     * Returns the number of rounds in the game.
     *
     * Subclasses that override this method should call super.getNumRounds() to ensure the base number of rounds is returned,
     * and then add any additional behavior specific to the subclass.
     *
     * @return The number of rounds in the game
     */
    public int getNumRounds() {
        return this.numRounds;
    }

    /**
     * This is the constructor for the Game class.
     * It initializes the board, players, and number of rounds of the game.
     *
     * @param aboard The board of the game
     * @param numPlayers The number of players in the game
     * @param numofRounds The number of rounds in the game
     */

    public Game(final Space[] aboard, final int numPlayers, final int numofRounds) {
        this.board = aboard;
        players = new Player[numPlayers];

        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player("Player " + (i + 1));

            this.numRounds = numofRounds;
        }
    }


    /**
     * This method starts and plays the game.
     * It keeps playing rounds until a player wins or the maximum number of rounds is reached.
     */

    public void playRound() {
        int currentplayer = 0;
        int grounds = 0;
        while (true) {
            Player player = players[currentplayer];
            if (!player.isBankrupt()) {
                int roll1 = dice.roll();
                int roll2 = dice.roll();
                System.out.println(player.getName() + " rolled a " + roll1 + " & " + roll2 + ".");

                if (player.getPosition() + roll1 + roll2 >= board.length) {
                    int receivings = 200 + (int) (player.propertiesValue() * 0.01f);
                    player.receive(receivings);
                    System.out.println(player.getName() + " passed a round and recived £" + receivings);
                }

                player.setPosition((player.getPosition() + roll1 + roll2) % board.length);
                Space space = board[player.getPosition()];
                System.out.println(player.getName() + " landed on " + space.getName() + "at space " + player.getPosition());
                space.action(player, roll1, roll2);
            }
            currentplayer = (currentplayer + 1) % players.length;

            int bankruptPlayers = 0;
            Player last = null;
            for (Player p : players) {
                if (p.isBankrupt()) {
                    bankruptPlayers++;
                } else {
                    last = p;
                }
            }


            if (bankruptPlayers == players.length - 1) {
                System.out.println(last.getName() + " wins the game by default.");
                break;
            }

            if (currentplayer == 0) {
                grounds++;
                System.out.println("End of round " + grounds);

                if (grounds == numRounds) {
                    int highestAssets = 0;
                    List<Player> winners = new ArrayList<>();

                    for (Player p : players) {
                        if (!p.isBankrupt()) {
                            int assets = p.propertiesValue() + p.getMoney();
                            if (assets > highestAssets) {
                                highestAssets = assets;
                                winners.clear();
                            }

                            if (assets == highestAssets){
                                winners.add(p);
                        }
                        }
                    }

                    if (winners.size() == 1) {
                        System.out.println(winners.get(0).getName() + " wins the game with assets £" + highestAssets + ".");
                    }else {
                        System.out.println("It's a draw of assets £" + highestAssets + " between:");
                        for (Player p : winners) {
                            System.out.println(p.getName());
                        }
                    }

                    break;
                }
            }
        }
    }
}
