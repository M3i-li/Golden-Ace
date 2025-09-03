package main;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Blackjack {

    private ArrayList<Card> deck;
    private Player player;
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

    public void templogo() {
        System.out.println("\n\n");
        System.out.println(" \t\t ____  _            _       _            _    ");
        System.out.println(" \t\t|  _ \\| |          | |     | |          | |   ");
        System.out.println(" \t\t| |_) | | __ _  ___| | __  | | ___   ___| | __");
        System.out.println(" \t\t|  _ <| |/ _` |/ __| |/ /  | |/ _ \\ / __| |/ /");
        System.out.println(" \t\t| |_) | | (_| | (__|   < |_| | (_) | (__|   < ");
        System.out.println(" \t\t|____/|_|\\__,_|\\___|_|\\_\\___/ \\___/ \\___|_|\\_\\");
        System.out.println(" \t\t                                              ");
        System.out.println(" \t\t                                              ");
    }

    ////// toString //////

    public String mainToString(ArrayList<Card> main) {
        StringBuilder sb = new StringBuilder();
        for (Card card : main) {
            sb.append(card.toString() + " ");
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
        ScreenGestion.clear();

        templogo();
        // Start.afficher_Txt("../resources/blackjack/blackjack.txt");

        setPlayerMise();

        // jeu
        boolean continuer = true;
        boolean aGagne = false;

        getCard(mainPlayer);
        getCard(mainDealer);

        while (continuer) {
            ScreenGestion.clear();
            templogo();

            afficherCards();

            char choix = getChoix();

            if (choix == 't') {
                getCard(mainPlayer);
                scorePlayer = getScore(mainPlayer);
                continuer = !estFini(continuer);
            } else if (choix == 'r') {
                while (scoreDealer < 17) {
                    getCard(mainDealer);
                    scoreDealer = getScore(mainDealer);
                }
                continuer = false;
            }

        }

        ScreenGestion.clearScreen();
        templogo();

        aGagne = aGagne();

        if (!aGagne) {
            miseTotale.AppliquerMalus(mise);
            afficherCards();
            System.out.println("\tDommage, vous n'avez pas battu la maison. Vous perdez votre mise de: " + mise
                    + " €. \n\tIl vous reste: " + miseTotale + " €.");
            if (miseTotale.getSolde() <= 0) {
                System.out.println(ScreenGestion.strRougeGras("\tVous n'avez plus d'argent pour continuer à jouer."));
            } else {
                System.out.println("\tVous avez maintenant: " + miseTotale + " €.");
                rejouer();
            }
        } else {
            gain = mise * 2;
            miseTotale.AppliquerBonus(gain);
            System.out.println("\n");
            afficherCards();
            System.out.println(ScreenGestion.strJauneGras("\n\tFélicitations, vous avez battu la maison! Vous gagnez: "
                    + gain + " €.\n\tVous avez maintenant: " + miseTotale + " €.\n"));
            rejouer();
        }
    }

    public char getChoix() {
        System.out.println("\tVoulez-vous tirer une carte 't' ou rester 'r' ?\n");
        Scanner scanner = new Scanner(System.in);
        char input = scanner.nextLine().toLowerCase().charAt(0);
        while (input != 't' && input != 'r') {
            System.out.println(
                    ScreenGestion.strRougeGras("\tVeuillez entrer 't' pour tirer une carte ou 'r' pour rester."));
            input = scanner.nextLine().toLowerCase().charAt(0);
        }
        return input;
    }

    public void afficherCards() {
        System.out.println("\tMain du joueur : " + mainToString(mainPlayer) + " | Score : " + getScore(mainPlayer));
        System.out.println();
        System.out.println("\tMain du dealer : " + mainToString(mainDealer) + " | Score : " + getScore(mainDealer));
    }

    public boolean estFini(boolean continuer) {

        if (continuer && (scoreDealer > 21 || scorePlayer > 21)) {
            return true;
        }
        return false;
    }

    public boolean aGagne() {
        boolean dGagne = true;
        boolean pGagne = true;

        if (scoreDealer > 21) {
            dGagne = false;
        }
        if (scorePlayer > 21) {
            pGagne = false;
        }
        if (scoreDealer > scorePlayer && scoreDealer < 21) {
            dGagne = true;
            pGagne = false;
        } else if (scorePlayer > scoreDealer && scorePlayer < 21) {
            pGagne = true;
            dGagne = false;
        }

        return pGagne && !dGagne;
    }

    public void getCard(ArrayList<Card> main) {
        if (deck.size() > 0) {
            main.add(deck.get(0));
            deck.remove(0);
        } else {
            System.out.println(ScreenGestion.strRougeGras("\tLe deck est vide !"));
        }
    }

    public int getScore(ArrayList<Card> main) {
        int score = 0;
        int nbAs = 0;
        for (Card card : main) {

            if (card.getValue() == 1) { // Si c'est un As
                nbAs++;
                score += 11; // Compter l'As comme 11 pour l'instant
            } else if (card.getValue() >= 10) { // Si c'est un 10, Valet, Dame ou Roi
                score += 10;
            } else {
                score += card.getValue();
            }
        }
        // Ajuster le score si on a des As et que le score dépasse 21
        while (score > 21 && nbAs > 0) {
            score -= 10; // Compter l'As comme 1 au lieu de 11
            nbAs--;
        }
        return score;
    }

    public int setPlayerMise() {
        System.out.println("\t" + miseTotale);
        boolean valid = false;

        while (!valid) {
            try {
                System.out.println("\tCombien voulez-vous miser ?\n");
                Scanner scanner = new Scanner(System.in);
                int input = scanner.nextInt();
                while (input <= 0 || input > miseTotale.getSolde()) {
                    System.out.println(ScreenGestion.strRougeGras(
                            "\tVeuillez entrer une mise valide (positive et inférieure ou égale à votre argent : "
                                    + miseTotale + ") :"));
                    input = scanner.nextInt();
                }
                mise = input;
                valid = true;
            } catch (IllegalArgumentException | InputMismatchException e) {
                System.out.println(ScreenGestion.strRougeGras("\tEntrée invalide. Veuillez entrer un nombre valide."));
            }
        }

        return mise;
    }

    public void rejouer() {
        try {
            System.out.println("\tVoulez-vous continuer à jouer ? (oui/non)");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine().toLowerCase();
            while (!input.equals("oui") && !input.equals("non")) {
                System.out.println(ScreenGestion.strRougeGras("\tVeuillez répondre par 'oui' ou 'non'."));
                input = scanner.nextLine().toLowerCase();
            }
            if (input.equals("oui")) {
                Blackjack newGame = new Blackjack(player);
                Start.clear();
                newGame.play();
            } else {
                Start.clear();
                System.out.println(ScreenGestion.strJauneGras(
                        "\tMerci d'avoir joué au Mastermind! Vous repartez avec: " + miseTotale + " €.\n"));
                Start.retourMenuPrincipal(player);
            }
        } catch (Exception e) {
            System.out.println(ScreenGestion.strRougeGras("\tErreur lors de la lecture de l'entrée utilisateur."));
        }
    }

    public void afficherRegles() {
    }

    public void afficherIntroJeu() {
    }

    public static void main(String[] args) {
        Player joueur = new Player("Joueur1");
        Blackjack game = new Blackjack(joueur);
        game.play();
    }

}
