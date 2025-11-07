package com.cm6123.monopoly.Player;

import com.cm6123.monopoly.Players.Player;
import com.cm6123.monopoly.Space.Property;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class PlayerTest {
    Player player;

    @BeforeEach
    void setUp() {
        player = new Player("Test Player");
    }

    @Test
    void getNameReturnsCorrectName() {
        assertEquals("Test Player", player.getName());
    }

    @Test
    void getMoneyReturnsCorrectAmount() {
        assertEquals(1000, player.getMoney());
    }

    @Test
    void payDeductsCorrectAmount() {
        player.pay(500);
        assertEquals(500, player.getMoney());
    }

    @Test
    void payHandlesInsufficientFunds() {
        player.pay(2000);
        assertTrue(player.isBankrupt());
    }

    @Test
    void receiveAddsCorrectAmount() {
        player.receive(500);
        assertEquals(1500, player.getMoney());
    }

    @Test
    void isBankruptReturnsCorrectValue() {
        assertFalse(player.isBankrupt());
        player.pay(2000);
        assertTrue(player.isBankrupt());
    }

    @Test
    void getPositionReturnsCorrectPosition() {
        assertEquals(0, player.getPosition());
    }

    @Test
    void setPositionSetsCorrectPosition() {
        player.setPosition(5);
        assertEquals(5, player.getPosition());
    }

    @Test
    void addPropertyAddsProperty() {
        Property property = new Property("Test Property", 500, 50);
        player.addProperty(property);
        assertEquals(500, player.propertiesValue());
    }

    @Test
    void propertiesValueReturnsCorrectValue() {
        Property property1 = new Property("Test Property 1", 500, 50);
        Property property2 = new Property("Test Property 2", 300, 30);
        player.addProperty(property1);
        player.addProperty(property2);
        assertEquals(800, player.propertiesValue());
    }
}

