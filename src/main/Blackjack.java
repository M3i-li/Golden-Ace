package main;

import java.util.ArrayList;

public class Blackjack {

    private ArrayList<Card> deck;
    private ArrayList<Card> defausse;
    private Player player;
    private Player dealer;
    
    public Blackjack(Player player) {
        this.deck = Card.createDeck();
        this.defausse = Card.createEmptyDeck();
        this.player = player;
        this.dealer = createDealer();
    }

    public Player createDealer() {
        return new Player("Dealer");
    }


    ////// implements Jeu //////
    public void play() {
        // TODO: play
    }

    public void rejouer() {
        // TODO: rejouer
    }

    public void afficherRegles() {}
    public void afficherIntroJeu() {}

}
