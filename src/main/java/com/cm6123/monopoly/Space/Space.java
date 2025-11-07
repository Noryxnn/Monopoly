package com.cm6123.monopoly.Space;

import com.cm6123.monopoly.Players.Player;

/**
 * This is an abstract class that represents a space on the Monopoly board.
 * Each space has a name and an action that is performed when a player lands on it.
 * The specific action is determined by the subclasses of Space.
 */

public abstract class Space {

    /**
     * The name of the space.
     */

    private String name;

    /**
     * This is the constructor for the Space class.
     * It initializes the name of the space.
     *
     * @param playername The name of the space
     */

    public Space(final String playername) {
        this.name = playername;
    }

    /**
     * This method returns the name of the space.
     *
     * @return The name of the space
     */

    public String getName() {
        return name;
    }

    /**
     * This is an abstract method that is meant to be overridden by subclasses of Space.
     * It defines the action that is performed when a player lands on this space.
     *
     * @param player The player who lands on the space
     * @param roll1  The first dice roll that moved the player to this space
     * @param roll2  The second dice roll that moved the player to this space
     */

    public abstract void action(Player player, int roll1, int roll2);
}
