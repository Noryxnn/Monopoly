package com.cm6123.monopoly.Space;

import com.cm6123.monopoly.Players.Player;

/**
 * This class represents a Road space on the Monopoly board.
 * It extends the abstract Space class and overrides the action method.
 */

public class Road extends Space {

    /**
     * This is the constructor for the Road class.
     * It initializes the name of the road by calling the constructor of the superclass (Space).
     *
     * @param name The name of the road
     */
    public Road(final String name) {
        super(name);
    }

    /**
     * This method overrides the abstract action method in the Space class.
     * Currently, it does not perform any action when a player lands on a Road.
     *
     * @param player The player who lands on the road
     * @param roll1  The first dice roll that moved the player to this road
     * @param roll2  The second dice roll that moved the player to this road
     */
    @Override
    public void action(final Player player, final int roll1, final int roll2) {
    }
}
