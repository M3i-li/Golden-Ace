package main;

import java.util.ArrayList;

public class Card {
    CardColor color;
    int value;

    public Card(CardColor color, int value) {
        this.color = color;
        this.value = value;
    }

    public CardColor getColor() {
        return color;
    }

    public int getValue() {
        return value;
    }

    public static ArrayList<Card> createDeck() { // deck trié
        ArrayList<Card> deck = new ArrayList<Card>(52);
        for (CardColor color : CardColor.values()) {
            for (int value = 1; value < 14; value++) {
                deck.add(new Card(color, value));
            }
        }
        return deck;
    }

    public static ArrayList<Card> createEmptyDeck() {
        return new ArrayList<Card>(52);
    }

    public void mixeDeck(ArrayList<Card> deck) {
        ArrayList<Card> newDeck = new ArrayList<Card>();
        while (deck.size() > 0) {
            int index = (int) (Math.random() * deck.size());
            newDeck.add(deck.get(index));
            deck.remove(index);
        }
        deck.addAll(newDeck);
    }

}
