package com.cm6123.monopoly.Space;

import com.cm6123.monopoly.Players.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class SpaceTest {
    Player player;
    Player player1;
    Player player2;
    Property property;


    @BeforeEach
    void setUp() {
        player = new Player("Test Player");
        player1 = new Player("Test Player 1");
        player2 = new Player("Test Player 2");
        property = new Property("Test Property", 500, 50);
    }

    @Test
    void roadDoesNotChangePlayerMoney() {
        Road road = new Road("Test Road");
        int initialMoney = player.getMoney();
        road.action(player, 2, 3);
        assertEquals(initialMoney, player.getMoney());
    }

    @Test
    void taxOfficeDeductsMoney() {
        TaxOffice taxOffice = new TaxOffice("Test Tax Office");
        int initialMoney = player.getMoney();
        taxOffice.action(player, 2, 3);
        assertTrue(player.getMoney() < initialMoney);
    }

    @Test
    void stationDeductsMoney() {
        Station station = new Station("Test Station", 50);
        int initialMoney = player.getMoney();
        station.action(player, 2, 3);
        assertTrue(player.getMoney() < initialMoney);
    }

    @Test
    void testLowestValuePropertyRemoval() {
        // Create a player
        Player player = new Player("Test Player");

        // Create properties with different purchase prices
        Property property1 = new Property("Property 1", 500, 50);
        Property property2 = new Property("Property 2", 300, 30);
        Property property3 = new Property("Property 3", 400, 40);

        // Add properties to the player
        player.addProperty(property1);
        player.addProperty(property2);
        player.addProperty(property3);

        // Call the method that contains the code snippet you provided
        player.removeLowestValueProperty(); // Assuming this is the method name

        // Assert that the property with the lowest purchase price has been removed
        assertFalse(player.getProperties().contains(property2));

        // Assert that the player's money has increased by half of the purchase price of the removed property
        assertEquals(1000 + (300 / 2), player.getMoney());
    }

    @Test
    void testConstructor() {
        assertEquals("Test Property", property.getName());
        assertEquals(500, property.getPurchasePrice());
    }

    @Test
    void testUnown() {
        player.addProperty(property);
        property.unown();
        assertNull(property.getOwner());
    }

    @Test
    public void testConstructorWithInvalidParameters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Property("Park Lane", 600, 60);
        });
    }

    @Test
    public void testGetPurchasePrice() {
        Property property = new Property("Park Lane", 350, 35);
        assertEquals(350, property.getPurchasePrice());
    }

    @Test
    public void testPurchaseProperty_PlayerHasEnoughMoney() {
        Player player = mock(Player.class);
        when(player.getMoney()).thenReturn(600);
        Property property = new Property("Park Lane", 350, 35);
        property.purchaseProperty(player);
        verify(player, times(1)).pay(350);
        assertEquals(player, property.getOwner());
    }

    @Test
    public void testPurchaseProperty_PlayerDoesNotHaveEnoughMoney() {
        Player player = mock(Player.class);
        when(player.getMoney()).thenReturn(300);
        Property property = new Property("Park Lane", 350, 35);
        property.purchaseProperty(player);
        verify(player, times(0)).pay(350);
        assertNull(property.getOwner());
    }
}
