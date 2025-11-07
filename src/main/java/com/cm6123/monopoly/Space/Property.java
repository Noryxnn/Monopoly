package com.cm6123.monopoly.Space;

import com.cm6123.monopoly.Players.Player;

/**
 * This class represents a Property space on the Monopoly board.
 * It extends the abstract Space class and overrides the action method.
 * Each Property has a purchase price, rent, and an owner.
 */
public class Property extends Space {
    /**
     * The maximum price that a property can be purchased for in the game.
     * This is a constant value and cannot be changed once set.
     */
    private static final int MAX_PROPERTY_PRICE = 500;
    /**
     * The maximum percentage of the purchase price that can be set as the rent for a property.
     * This is a constant value and cannot be changed once set.
     */
    private static final double MAX_RENT_PERCENTAGE = 0.1f;
    /**
     * The purchase price of the property. This is the amount a player must pay to buy the property when they land on it.
     */
    private final int purchasePrice;
    /**
     * The rent of the property. This is the amount a player must pay to the owner of the property when they land on it.
     */
    private final int rent;
    /**
     * The owner of the property. This is the player who owns the property.
     */
    private Player owner;
    /**
     * This is the constructor for the Property class.
     * It initializes the name, purchase price, and rent of the property by calling the constructor of the superclass (Space).
     * It also validates the purchase price and rent.
     *
     * @param name The name of the property
     * @param proppurchaseprice The purchase price of the property
     * @param rentprice The rent of the property
     * @throws IllegalArgumentException If the purchase price or rent is invalid
     */

    public Property(final String name, final int proppurchaseprice, final int rentprice) {
        super(name);
        this.purchasePrice = proppurchaseprice;
        this.rent = rentprice;

        if (proppurchaseprice < 0 || proppurchaseprice > MAX_PROPERTY_PRICE
                ||
                rentprice < 0 || rentprice > proppurchaseprice * MAX_RENT_PERCENTAGE) {
            throw new IllegalArgumentException("Invalid property price or rent.");
        }
    }

    /**
     * This method overrides the abstract action method in the Space class.
     * It defines the action that is performed when a player lands on a Property.
     * If the property is unowned, the player has the option to purchase it.
     * If the property is owned by another player, the player pays rent to the owner.
     *
     * @param player The player who lands on the property
     * @param roll1  The first dice roll that moved the player to this property
     * @param roll2  The second dice roll that moved the player to this property
     */

    public void action(final Player player, final int roll1, final int roll2) {
        if (owner == null) {
            System.out.println("This property is unowned. Would you like to purchase it for £" + purchasePrice + "?");

            String response = Player.validStringInput("Enter 'yes' or 'no': ", new String[]{"yes", "no"});

            if (response.equals("yes")) {
                purchaseProperty(player);
            }
        } else if (owner != player) {
            payRent(player);
        }
    }

    public final void purchaseProperty(final Player player) {
        if (player.getMoney() >= purchasePrice) {
            player.pay(purchasePrice);
            player.addProperty(this);
            owner = player;
            System.out.println(player.getName() + " purchased " + this.getName() + " for £" + purchasePrice + ".");
        } else {
            System.out.println(player.getName() + " does not have enough money to purchase " + this.getName() + ".");
        }
    }

    public void payRent(final Player player) {
        player.pay(rent);
        owner.receive(rent);
        System.out.println(player.getName() + " paid £" + rent + " in rent to " + owner.getName() + ".");
    }

    /**
     * This method returns the purchase price of the property.
     *
     * @return The purchase price of the property
     */
    public int getPurchasePrice() {
        return purchasePrice;
    }

    /**
     * This method sets the owner of the property to null, effectively making it unowned.
     */
    public void unown() {
        owner = null;
    }
    /**
     * This method sets the owner of the property to null, effectively making it unowned.
     */
    public Player getOwner() {
        return this.owner;
    }
}
