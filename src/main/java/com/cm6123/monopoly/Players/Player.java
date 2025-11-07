package com.cm6123.monopoly.Players;

import com.cm6123.monopoly.Space.Property;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This class represents a Player in the Monopoly game.
 * Each player has a name, a list of properties they own, an amount of money, and a position on the board.
 */

public class Player {
    /**
     * Sets the amount of money the player has.
     * <p>
     * This method should be overridden with care. Ensure that the overriding method
     * does not allow the player's money to be set to a negative value.
     *
     * @param pmoney The new amount of money the player should have
     */
    public final void setMoney(final int pmoney) {
        this.money = pmoney;
    }

    /**
     * A Scanner object for reading the user's input from the console.
     * It is declared as static final because it is a constant that is shared among all instances of the Player class.
     */
    private static final Scanner SCANNER = new Scanner(System.in);
    /**
     * The name of the player. It is declared as final because it cannot be changed once it is initialized.
     */
    private final String name;
    /**
     * A list of properties owned by the player.
     */
    private List<Property> properties;
    /**
     * The amount of money the player has.
     */
    private int money;
    /**
     * The position of the player on the board.
     */
    private int position;

    /**
     * This is the constructor for the Player class.
     * It initializes the name, money, position, and properties of the player.
     *
     * @param playername The name of the player
     */
    public Player(final String playername) {
        this.name = playername;
        this.money = 1000;
        this.position = 0;
        properties = new ArrayList<>();
    }

    /**
     * This method prompts the user for an integer input and validates it.
     * It keeps prompting until the user enters a valid integer between the specified minimum and maximum.
     *
     * @param prompt The prompt to display to the user
     * @param min The minimum valid integer
     * @param max The maximum valid integer
     * @return The valid integer input from the user
     */
    public static int validIntegerInput(final String prompt, final int min, final int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int input = Integer.parseInt(SCANNER.nextLine());
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }

    /**
     * This method prompts the user for a string input and validates it.
     * It keeps prompting until the user enters a valid string from the specified array of valid inputs.
     *
     * @param prompt The prompt to display to the user
     * @param validInputs The array of valid string inputs
     * @return The valid string input from the user
     */

    public static String validStringInput(final String prompt, final String[] validInputs) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine();
            for (String validInput : validInputs) {
                if (input.equalsIgnoreCase(validInput)) {
                    return input;
                }
            }
            System.out.println("Please enter a valid input");
        }
    }

    /**
     * This method returns the name of the player.
     *
     * @return The name of the player
     */

    public String getName() {
        return name;
    }

    /**
     * This method returns the amount of money the player has.
     *
     * @return The amount of money the player has
     */

    public int getMoney() {
        return money;
    }

    /**
     * This method deducts a specified amount from the player's money.
     * If the player does not have enough money, they sell their properties until they have enough.
     *
     * @param purchasePrice The amount to deduct from the player's money
     */

    public void pay(final int purchasePrice) {
        money -= purchasePrice;

        while (money < 0) {
            if (properties.isEmpty()) {
                System.out.println(name + " has insufficient funds and is bankrupt.");
                break;
            }

            int lowestValue = properties.get(0).getPurchasePrice();
            Property lowestValueProperty = properties.get(0);

            for (int i = 1; i < properties.size(); i++) {
                Property property = properties.get(i);
                if (property.getPurchasePrice() < lowestValue) {
                    lowestValue = property.getPurchasePrice();
                    lowestValueProperty = property;
                }
            }

            lowestValueProperty.unown();
            properties.remove(lowestValueProperty);
            money += lowestValue / 2;
        }
    }

    /**
     * This method adds a specified amount to the player's money.
     *
     * @param amount The amount to add to the player's money
     */

    public void receive(final int amount) {
        money += amount;
    }

    /**
     * This method checks if the player is bankrupt.
     *
     * @return True if the player is bankrupt, false otherwise
     */
    public boolean isBankrupt() {
        return money < 0;
    }

    /**
     * This method returns the player's position on the board.
     *
     * @return The player's position on the board
     */

    public int getPosition() {
        return position;
    }

    /**
     * This method sets the player's position on the board to a specified position.
     *
     * @param playerposition The new position of the player on the board
     */

    public void setPosition(final int playerposition) {
        this.position = playerposition;
    }

    /**
     * This method adds a property to the player's list of properties.
     *
     * @param property The property to add to the player's list of properties
     */

    public void addProperty(final Property property) {
        properties.add(property);
    }

    /**
     * This method calculates and returns the total value of the player's properties.
     *
     * @return The total value of the player's properties
     */

    public int propertiesValue() {
        int totalValue = 0;
        for (Property property : properties) {
            totalValue += property.getPurchasePrice();
        }
        return totalValue;
    }
    /**
     * Returns the properties owned by the player.
     *
     * Subclasses that override this method should call super.getProperties() to ensure the base properties are returned,
     * and then add any additional behavior specific to the subclass.
     *
     * @return The properties owned by the player
     */
    public List<Property> getProperties() {
        return this.properties;
    }
    /**
     * Removes the property with the lowest purchase price from the player's list of properties.
     * The player receives half of the purchase price of the property.
     *
     * Subclasses that override this method should call super.removeLowestValueProperty() to ensure the base behavior is executed,
     * and then add any additional behavior specific to the subclass.
     */
    public void removeLowestValueProperty() {
        if (!properties.isEmpty()) {
            int lowestValue = properties.get(0).getPurchasePrice();
            Property lowestValueProperty = properties.get(0);

            for (int i = 1; i < properties.size(); i++) {
                Property property = properties.get(i);
                if (property.getPurchasePrice() < lowestValue) {
                    lowestValue = property.getPurchasePrice();
                    lowestValueProperty = property;
                }
            }

            lowestValueProperty.unown();
            properties.remove(lowestValueProperty);
            money += lowestValue / 2;
        }
    }
}
