package com.cm6123.monopoly.Board;

import com.cm6123.monopoly.Space.Space;
import com.cm6123.monopoly.Space.Road;
import com.cm6123.monopoly.Space.Property;
import com.cm6123.monopoly.Space.Station;
import com.cm6123.monopoly.Space.TaxOffice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

public class BoardTest {
    private static final Random RANDOM = new Random();

    @Test
    void boardContainsProperty() {
        int numSpaces = 40;
        Space[] board = Board.generateBoard(numSpaces);

        boolean containsProperty = false;
        for (Space space : board) {
            if (space instanceof Property) {
                containsProperty = true;
                break;
            }
        }

        assertTrue(containsProperty, "Board should contain a Property");
    }

    @Test
    void boardContainsStation() {
        int numSpaces = 40;
        Space[] board = Board.generateBoard(numSpaces);

        boolean containsStation = false;
        for (Space space : board) {
            if (space instanceof Station) {
                containsStation = true;
                break;
            }
        }

        assertTrue(containsStation, "Board should contain a Station");
    }

    @Test
    void boardContainsTaxOffice() {
        int numSpaces = 40;
        Space[] board = Board.generateBoard(numSpaces);

        boolean containsTaxOffice = false;
        for (Space space : board) {
            if (space instanceof TaxOffice) {
                containsTaxOffice = true;
                break;
            }
        }

        assertTrue(containsTaxOffice, "Board should contain a TaxOffice");
    }

    @Test
    void boardHasCorrectNumberOfSpaces() {
        int numSpaces = 40;
        Space[] board = Board.generateBoard(numSpaces);

        int roadCount = 0;
        int propertyCount = 0;
        int stationCount = 0;
        int taxOfficeCount = 0;

        for (Space space : board) {
            if (space instanceof Road) {
                roadCount++;
            } else if (space instanceof Property) {
                propertyCount++;
            } else if (space instanceof Station) {
                stationCount++;
            } else if (space instanceof TaxOffice) {
                taxOfficeCount++;
            }
        }

        assertEquals((int) (numSpaces * 0.35f), roadCount, "Board should contain correct number of Road spaces");
        assertEquals((int) (numSpaces * 0.35f), propertyCount, "Board should contain correct number of Property spaces");
        assertEquals((int) (numSpaces * 0.2f), stationCount, "Board should contain correct number of Station spaces");
        assertEquals((int) (numSpaces * 0.1f), taxOfficeCount, "Board should contain correct number of TaxOffice spaces");
    }
}

