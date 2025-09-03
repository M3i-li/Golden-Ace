package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Blackjack {

    private ArrayList<Card> deck;
    private Player player;
    private Player dealer;
    private ArrayList<Card> mainPlayer;
    private ArrayList<Card> mainDealer;
    private int scorePlayer;
    private int scoreDealer;

    private int mise;
    private Argent miseTotale;
    private int gain;

    public Blackjack(Player player) {
        this.deck = Card.createDeck();
        mixeDeck();
        this.player = player;
        this.dealer = createDealer();
        this.mainPlayer = createEmptyMain();
        this.mainDealer = createEmptyMain();
        this.scorePlayer = 0;
        this.scoreDealer = 0;

        this.miseTotale = player.getSolde();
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
 

    ////// getters & setters //////
    public ArrayList<Card> getDeck() {
        return deck;
    }

    public void setDeck(ArrayList<Card> deck) {
        this.deck = deck;
    }

    ////// implements Jeu //////
    public void play() {
        Start.afficher_Txt("../resources/mastermind/mastermind.txt");

        setPlayerMise();
        
        // jeu
        boolean continuer = true;
        boolean aGagne = false;
        
        while (continuer) {

            getCard(mainPlayer);
            getCard(mainDealer);

            afficherCards();

            char choix = getChoix(); 

            if (choix == 't') {
                getCard(mainPlayer);
                scorePlayer = getScore(mainPlayer);
                scoreDealer = getScore(mainDealer);
            } else if (choix == 'r') {
                while (scoreDealer < 17) {
                    getCard(mainDealer);
                    scoreDealer = getScore(mainDealer);
                }
                scorePlayer = getScore(mainPlayer);
                scoreDealer = getScore(mainDealer);
                continuer = false;
            }
            continuer = estFini();
            aGagne = aGagne();
        }
        
        
        if (!aGagne) {
            miseTotale.AppliquerMalus(mise);
            System.out.println("Dommage, vous n'avez pas battu la maison. Vous perdez votre mise de: " + mise + " €. Il vous reste: " + miseTotale + " €.");
            if (miseTotale.getSolde() <= 0) {
                System.out.println("Vous n'avez plus d'argent pour continuer à jouer.");
            }
            else {
                System.out.println("Vous avez maintenant: " + miseTotale + " €.");
                rejouer();
            }
        }
    }


    public char getChoix() {
        System.out.println("Voulez-vous tirer une carte 't' ou rester 'r' ?");
        Scanner scanner = new Scanner(System.in);
        char input = scanner.nextLine().toLowerCase().charAt(0);
        while (input != 't' && input != 'r') {
            System.out.println("Veuillez entrer 't' pour tirer une carte ou 'r' pour rester.");
            input = scanner.nextLine().toLowerCase().charAt(0);
        }
        return input;
    }

    public void afficherCards() {
        System.out.println("Main du joueur : " + mainToString(mainPlayer) + " | Score : " + getScore(mainPlayer));
        System.out.println();
        System.out.println("Main du dealer : " + mainToString(mainDealer) + " | Score : " + getScore(mainDealer));
    }

    public boolean estFini() {
        if (scoreDealer>= 21 || scorePlayer >= 21) {
            return true;
        }return false;
    }

    public boolean aGagne() {
        boolean dGagne = false;
        boolean pGagne = false;

        if (scoreDealer == 21){
            dGagne = true;
        }
        if (scorePlayer == 21){
            pGagne = true;
        }
        if (scoreDealer> scorePlayer && scoreDealer < 21){
            dGagne = true;
        }else if (scorePlayer> scoreDealer && scorePlayer < 21){
            pGagne = true;
        }

        return pGagne && !dGagne;
    }

    public void getCard(ArrayList<Card> main) {
        if (deck.size() > 0) {
            main.add(deck.get(0));
            deck.remove(0);
        } else {
            System.out.println("Le deck est vide !");
        }
    }

    public int getScore(ArrayList<Card> main) {
        int score = 0;
        int nbAs = 0;
        for (Card card : main) {
            score += card.getValue();
            if (card.getValue() == 11) { // Si c'est un As
                nbAs++;
            }
        }
        // Ajuster le score si on a des As et que le score dépasse 21
        while (score > 21 && nbAs > 0) {
            score -= 10; // Compter l'As comme 1 au lieu de 11
            nbAs--;
        }
        return score;
    }

    public int setPlayerMise(){
        System.out.println(miseTotale);
        try{
            System.out.println("Combien voulez-vous miser ?");
            Scanner scanner = new Scanner(System.in);
            int input = scanner.nextInt();
            while (input <= 0 || input > miseTotale.getSolde()) {
                System.out.println("Veuillez entrer une mise valide (positive et inférieure ou égale à votre argent : " + miseTotale + ") :");
                input = scanner.nextInt();
            }
            mise = input;
        } catch (IllegalArgumentException e){
            System.out.println(e);
        }
        return mise;
    }

    public void rejouer() {
        try{
            System.out.println("Voulez-vous continuer à jouer ? (oui/non)");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine().toLowerCase();
            while (!input.equals("oui") && !input.equals("non")) {
                System.out.println("Veuillez répondre par 'oui' ou 'non'.");
                input = scanner.nextLine().toLowerCase();   
            }
            if(input.equals("oui")){
                Blackjack newGame = new Blackjack(player);
                Start.clear();
                newGame.play();
            }else {
                Start.clear();
                System.out.println("Merci d'avoir joué au Mastermind! Vous repartez avec: " + miseTotale + " €.\n");
                Start.retourMenuPrincipal(player);
            }
        }catch (Exception e){
            System.out.println("Erreur lors de la lecture de l'entrée utilisateur.");
        }
    }

    public void afficherRegles() {
    }

    public void afficherIntroJeu() {
    }

}
