package com.cm6123.monopoly.Space;
import com.cm6123.monopoly.Players.Player;

/**
 * This class represents a Station space on the Monopoly board.
 * It extends the abstract Space class and overrides the action method.
 * Each Station has a unit price, which is used to calculate the ticket price when a player lands on it.
 */
public class Station extends Space{
    /**
     * The unit price of the station. This is the amount a player must pay per point of dice roll when they land on this station.
     */
    private int unitPrice;

    /**
     * This is the constructor for the Station class.
     * It initializes the name and unit price of the station by calling the constructor of the superclass (Space).
     * It also validates the unit price.
     *
     * @param name The name of the station
     * @param theunitPrice The unit price per point of dice roll
     * @throws IllegalArgumentException If the unit price is negative
     */

    public Station(final String name, final int theunitPrice) {
        super(name);

        if (theunitPrice < 0) {
            throw new IllegalArgumentException("Unit price must be a positive integer");
        }
        this.unitPrice = theunitPrice;
    }

    /**
     * This method overrides the abstract action method in the Space class.
     * It defines the action that is performed when a player lands on a Station.
     * The player pays a ticket price, which is calculated as the sum of the dice roll multiplied by the unit price.
     *
     * @param player The player who lands on the station
     * @param roll1  The first dice roll that moved the player to this station
     * @param roll2  The second dice roll that moved the player to this station
     */

    @Override
    public void action(final Player player, final int roll1, final int roll2) {
        int ticketPrice = (roll1 + roll2) * unitPrice;
        player.pay(ticketPrice);
        System.out.println(player.getName() + " payed £" + ticketPrice + " for landing on " + getName());
    }
}
