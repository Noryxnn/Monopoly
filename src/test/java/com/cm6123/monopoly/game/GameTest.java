package com.cm6123.monopoly.game;

import com.cm6123.monopoly.Players.Player;
import com.cm6123.monopoly.Space.Space;
import com.cm6123.monopoly.dice.Dice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class GameTest {
    Game game;
    Space[] board;
    int numPlayers;
    int numRounds;




    @Mock
    Player player1, player2;

    @Mock
    Space space;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        board = new Space[40];
        for (int i = 0; i < board.length; i++) {
            board[i] = Mockito.mock(Space.class);
        }

        numPlayers = 2;
        numRounds = 10;

        Player[] players = {player1, player2};
        game = new Game(board, numPlayers, numRounds);
    }

    @Test
    void gameInitializesCorrectly() {
        assertNotNull(game);
        assertEquals(numPlayers, game.getPlayers().length);
        assertEquals(numRounds, game.getNumRounds());
    }
    @Test
    void testGetCurrentPlayer() {
        assertEquals(0, game.getCurrentPlayer(), "Initial current player should be 0");
    }
    @Test
    void testGetBoard() {
        assertArrayEquals(board, game.getBoard(), "The returned board should match the initialized board");
    }
    @Test
    void testGetNumRounds() {
        assertEquals(numRounds, game.getNumRounds(), "The returned number of rounds should match the initialized number of rounds");
    }
    @Mock
    Dice dice;

    @Test
    void testPlayRoundPlayerWinsByDefault() {
        when(player1.isBankrupt()).thenReturn(false);
        when(player2.isBankrupt()).thenReturn(true);
        when(player1.getPosition()).thenReturn(0);
        when(player1.propertiesValue()).thenReturn(0);
        when(dice.roll()).thenReturn(1);

        game.playRound();
    }

}