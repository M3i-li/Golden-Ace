package main;

import java.util.Random;
import java.util.Scanner;

public class JeuMine {
    
    private int rows = 5;
    private int cols = 5;
    private boolean[][] mines;
    private boolean[][] revealed;
    private int totalMines;
    private double multiplier = 1.0;
    private boolean gameOver = false;
    private double initialBet;
    private int mise;
    private int miseTotale = 100;
    private int cellsRevealed = 0;

    public JeuMine() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez votre mise initiale: ");
        initialBet = scanner.nextDouble();
        System.out.print("Entrez le nombre de mines: ");
        totalMines = scanner.nextInt();
        initGame();
        play(scanner);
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

    private void play(Scanner scanner) {
        while (!gameOver) {
            printBoard();
            System.out.print("Entrez la ligne (0-" + (rows-1) + "): ");
            int r = scanner.nextInt();
            System.out.print("Entrez la colonne (0-" + (cols-1) + "): ");
            int c = scanner.nextInt();
            if (r < 0 || r >= rows || c < 0 || c >= cols || revealed[r][c]) {
                System.out.println("Case invalide ou déjà découverte.");
                continue;
            }
            if (mines[r][c]) {
                System.out.println("BOOM! Vous avez découvert une mine. Perdu!");
                gameOver = true;
                break;
            } else {
                revealed[r][c] = true;
                cellsRevealed++;
                multiplier += 0.2;
                System.out.println("Case sûre! Multiplicateur actuel: " + String.format("%.2f", multiplier));
                System.out.print("Voulez-vous continuer ? (o/n): ");
                String cont = scanner.next();
                if (!"o".equalsIgnoreCase(cont)) {
                    double gain = initialBet * multiplier;
                    System.out.println("Bravo! Vous repartez avec: " + String.format("%.2f", gain));
                    gameOver = true;
                }
            }
        }
    }

    private void printBoard() {
        System.out.println("Plateau:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (revealed[i][j]) {
                    System.out.print("O ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        new JeuMine();
    
    }
}
