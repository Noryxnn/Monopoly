package com.cm6123.monopoly.Space;

import com.cm6123.monopoly.Players.Player;

/**
 * This class represents a TaxOffice space on the Monopoly board.
 * It extends the abstract Space class and overrides the action method.
 * When a player lands on a TaxOffice, they pay a tax based on a percentage of their money.
 * The tax percentage is calculated as the sum of the dice roll, or the value of one dice if it was a double.
 */
public class TaxOffice extends Space {

    /**
     * This is the constructor for the TaxOffice class.
     * It initializes the name of the tax office by calling the constructor of the superclass (Space).
     *
     * @param name The name of the tax office
     */
    public TaxOffice(final String name) {
        super(name);
    }

    /**
     * This method overrides the abstract action method in the Space class.
     * It defines the action that is performed when a player lands on a TaxOffice.
     * The player pays a tax, which is calculated as a percentage of their money.
     * The tax percentage is the sum of the dice roll, or the value of one dice if it was a double.
     *
     * @param player The player who lands on the tax office
     * @param roll1  The first dice roll that moved the player to this tax office
     * @param roll2  The second dice roll that moved the player to this tax office
     */
    @Override
    public void action(final Player player, final int roll1, final int roll2) {
        int taxPercentage = roll1 == roll2 ? roll1 : roll1 + roll2;
        int taxAmount = (int) ((taxPercentage / 100.0) * player.getMoney());
        player.pay(taxAmount);
        System.out.println(player.getName() + " payed £" + taxAmount + " in taxes at " + getName());
    }
}
