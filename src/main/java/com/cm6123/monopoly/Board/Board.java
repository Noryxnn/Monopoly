package com.cm6123.monopoly.Board;
import com.cm6123.monopoly.Space.Space;
import com.cm6123.monopoly.Space.Property;
import com.cm6123.monopoly.Space.Road;
import com.cm6123.monopoly.Space.Station;
import com.cm6123.monopoly.Space.TaxOffice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

/**
 * This class is responsible for generating a random board configuration for the Monopoly game.
 */

public final class Board {

    private Board() {
    }

    /**
     * A Random object used for generating random numbers.
     */
    private static final Random RANDOM = new Random();

    /**
     * An array of names for the stations in the Monopoly game.
     */
    public static final String[] STATION_NAMES = new String[]{"Kings Cross", "Marylebone", "Fenchurch St", "Liverpool St"};
    /**
     * An array of names for the tax offices in the Monopoly game.
     */
    public static final String[] TAX_OFFICE_NAMES = new String[]{"Income Tax", "Super Tax"};
    /**
     * An array of names for the PropertyNames in the Monopoly game.
     */
    public static final String[] PROPERTY_NAMES = new String[]{"Old Kent Road", "Whitechapel Road", "The Angel Islington", "Euston Road", "Pentonville Road",
            "Pall Mall", "Whitehall", "Northumberland Avenue", "Bow Street", "Marlborough Street", "Vine Street",
            "The Strand", "Fleet Street", "Trafalgar Square", "Leicester Square", "Coventry Street",
            "Piccadilly", "Regent Street", "Oxford Street", "Bond Street", "Park Lane", "Mayfair"};

    /**
     * Generates a random board configuration.
     *
     * @param numSpaces The number of spaces on the board.
     * @return An array of Space objects representing the board configuration.
     */
    public static Space[] generateBoard(final int numSpaces) {
        Space[] board = new Space[numSpaces];
        board[0] = new Road("Home");

        int roadCount = (int) (numSpaces * 0.35f) - 1;
        int propertyCount = (int) (numSpaces * 0.35f);
        int stationCount = (int) (numSpaces * 0.2f);
        int taxOfficeCount = (int) (numSpaces * 0.1f);

        int i = 1;
        while (i < numSpaces) {
            double spaceRand = RANDOM.nextDouble();

            if (spaceRand < 0.35f) {
                if (roadCount > 0) {
                    board[i] = new Road("Road");
                    roadCount--;
                    i++;
                }
            }else if (spaceRand < 0.7f) {
                if (propertyCount > 0) {
                    String name = PROPERTY_NAMES[RANDOM.nextInt(PROPERTY_NAMES.length)];
                    int purchasedPrice = RANDOM.nextInt(50, 500);
                    int rent = (int) (purchasedPrice * RANDOM.nextDouble(0.025f, 0.1f));
                    board[i] = new Property(name, purchasedPrice, rent);
                    propertyCount--;
                    i++;
                }
            }else if (spaceRand < 0.9f) {
                if (stationCount > 0) {
                    String name = STATION_NAMES[RANDOM.nextInt(STATION_NAMES.length)];
                    int unitPrice = RANDOM.nextInt(25, 100);
                    board[i] = new Station(name, unitPrice);
                    stationCount--;
                    i++;
                }
            }else if (taxOfficeCount > 0) {
                String name = TAX_OFFICE_NAMES[RANDOM.nextInt(TAX_OFFICE_NAMES.length)];
                board[i] = new TaxOffice(name);
                taxOfficeCount--;
                i++;
            }else if (roadCount == 0 && propertyCount == 0 && stationCount == 0 && taxOfficeCount == 0) {
                board[i] = new Road("Road");
                i++;
            }
        }

        var list = new ArrayList<>(Arrays.asList(board));
        Collections.shuffle(list);

        for (int j = 1; j < numSpaces; j++) {
            board[j] = list.get(j);
            if (list.get(j).getName().equals("Home")) {
                board[j] = list.get(0);
            }
        }

        return board;
    }
}
