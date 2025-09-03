package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Blackjack {

    private ArrayList<Card> deck;
    private HashMap<CardColor, ArrayList<Integer>> defausse;
    private Player player;
    private Player dealer;
    private ArrayList<Card> mainPlayer;
    private ArrayList<Card> mainDealer;

    public Blackjack(Player player) {
        this.deck = Card.createDeck();
        mixeDeck();
        this.defausse = Card.createEmptyDefausse();
        this.player = player;
        this.dealer = createDealer();
        this.mainPlayer = createEmptyMain();
        this.mainDealer = createEmptyMain();
    }

    public Player createDealer() {
        return new Player("Dealer");
    }

    public ArrayList<Card> createEmptyMain() {
        return new ArrayList<Card>();
    }

    public void mixeDeck() {
        ArrayList<Card> newDeck = new ArrayList<Card>();
        while (deck.size() > 0) {
            int index = (int) (Math.random() * deck.size());
            newDeck.add(deck.get(index));
            deck.remove(index);
        }
        deck.addAll(newDeck);
        this.deck = newDeck;
    }

    ////// toString //////
    
    public String mainToString(ArrayList<Card> main) {
        StringBuilder sb = new StringBuilder();
        for (Card card : main) {
            sb.append(card.getColor().toString().charAt(0)).append(card.getValue()).append(" ");
        }
        return sb.toString().trim();
    }

    public String toStringColorList(CardColor color, ArrayList<Integer> values) {
        StringBuilder sb = new StringBuilder();
        sb.append(color.toString()).append(" : ");
        for (Integer cardValues : values) {
            sb.append(cardValues.toString()).append(" "); 
        }
        return sb.toString().trim();
    }

    public String defausseToString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<CardColor, ArrayList<Integer>> entry : defausse.entrySet()) {
            sb.append(toStringColorList(entry.getKey(), entry.getValue()));
        }
        return sb.toString();
    }   

    ////// getters & setters //////
    public ArrayList<Card> getDeck() {
        return deck;
    }

    public void setDeck(ArrayList<Card> deck) {
        this.deck = deck;
    }

    public HashMap<CardColor, ArrayList<Integer>> getDefausse() {
        return this.defausse;
    }

    public void setDefausse(ArrayList<Card> defausse) {
        this.defausse = defausse;
    }

    ////// implements Jeu //////
    public void play() {
        // TODO: play
    }

    public void rejouer() {
        // TODO: rejouer
    }

    public void afficherRegles() {
    }

    public void afficherIntroJeu() {
    }

}
