package main;

import java.util.Random;
import java.util.Scanner;

public class JeuMine extends Jeu{
    
    private int rows = 5;
    private int cols = 5;
    private boolean[][] mines;
    private boolean[][] revealed;
    private int[] positionBomb;
    private int totalMines;
    private double multiplier = 1.0;
    private boolean gameOver = false;
    private double initialBet;
    private Argent miseTotale;
    private boolean isABomb;

    public JeuMine(Player player) {
        this.player = player;
        this.miseTotale = player.getSolde();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenue dans le jeu de Démineur!");
        System.out.println("Votre solde actuel est de: " + player.getSolde() + " €");
         try{
            System.out.println("Combien voulez-vous miser ?");
            int input = scanner.nextInt();
            while (input <= 0 || input > miseTotale.getSolde()) {
                System.out.println("Veuillez entrer une mise valide (positive et inférieure ou égale à votre argent : " + miseTotale + ") :");
                input = scanner.nextInt();
            }
            initialBet = input;
        } catch (IllegalArgumentException e){
            System.out.println(e);
        }
        System.out.print("Entrez le nombre de mines: ");
        totalMines = scanner.nextInt();
        initGame();
        play();
    }

    private void initGame() {
        mines = new boolean[rows][cols];
        revealed = new boolean[rows][cols];
        Random rand = new Random();
        int placed = 0;
        while (placed < totalMines) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);
            if (!mines[r][c]) {
                mines[r][c] = true;
                placed++;
            }
        }
    }

    public void play() {
        while (!gameOver) {
            printBoard();
            Scanner scanner = new Scanner(System.in);
            System.out.print("Entrez la ligne (0-" + (rows-1) + "): ");
            int r = scanner.nextInt();
            System.out.print("Entrez la colonne (0-" + (cols-1) + "): ");
            int c = scanner.nextInt();
            if (r < 0 || r >= rows || c < 0 || c >= cols || revealed[r][c]) {
                System.out.println("Case invalide ou déjà découverte.");
                continue;
            }
            if (mines[r][c]) {
                revealed[r][c] = true;
                isABomb = true;
                positionBomb = new int[] {r,c};
                printBoard();
                System.out.println("BOOM! Vous avez découvert une mine. Perdu!");
                player.getSolde().retirerSolde(initialBet);
                System.out.println("Solde actuel: " + player.getSolde());
                rejouer();
                gameOver = true;
                break;
            } else {
                revealed[r][c] = true;
                printBoard();
                double increment = (0.1 * totalMines / (rows * cols));
                multiplier += increment;
                System.out.println("Case sûre! Multiplicateur actuel: " + multiplier);
                System.out.print("Voulez-vous continuer ? (o/n): ");
                String cont = scanner.next();
                if ("n".equalsIgnoreCase(cont)) {
                    double gain = initialBet * multiplier;
                    System.out.println("Bravo! Vous repartez avec: " + (int) gain);
                    player.getSolde().ajouterSolde(gain);
                    System.out.println("Solde actuel: " + player.getSolde());
                    rejouer();
                    gameOver = true;
                }
            }
        }
    }

    public void rejouer(){
        try{
            System.out.println("Voulez-vous continuer à jouer ? (oui/non)");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine().toLowerCase();
            while (!input.equals("oui") && !input.equals("non")) {
                System.out.println("Veuillez répondre par 'oui' ou 'non'.");
                input = scanner.nextLine().toLowerCase();   
            }
            if(input.equals("oui")){
                Start.clear();
                JeuMine newGame = new JeuMine(player);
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

    private void printBoard() {
        System.out.println("Plateau:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (revealed[i][j]) {
                    if (isABomb && positionBomb[0]==i && positionBomb[1]==j) {
                        System.out.print("💣");
                    }else {
                        System.out.print("⭐");
                    }
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Player joueur = new Player("Joueur1");
        new JeuMine(joueur);  
    }
}
