package main;

import java.util.Scanner;

public class SlotMachine {

    private SymboleSlotMachine symbole1;
    private SymboleSlotMachine symbole2;
    private SymboleSlotMachine symbole3;

    public SlotMachine() {
        this.symbole1 = getRandomSymbole();
        this.symbole2 = getRandomSymbole();
        this.symbole3 = getRandomSymbole();
    }

    public SymboleSlotMachine getSymbole1() {
        return symbole1;
    }

    public void setSymbole1(SymboleSlotMachine symbole1) {
        this.symbole1 = symbole1;
    }

    public SymboleSlotMachine getSymbole2() {
        return symbole2;
    }

    public void setSymbole2(SymboleSlotMachine symbole2) {
        this.symbole2 = symbole2;
    }

    public SymboleSlotMachine getSymbole3() {
        return symbole3;
    }

    public void setSymbole3(SymboleSlotMachine symbole3) {
        this.symbole3 = symbole3;
    }

    public SymboleSlotMachine getRandomSymbole() {
        int randomIndex = (int) (Math.random() * SymboleSlotMachine.values().length);

        SymboleSlotMachine symbole = SymboleSlotMachine.values()[randomIndex];
        return symbole;
    }

    public boolean EstDeuxPareil() {
        if (symbole1 == symbole2 || symbole1 == symbole3 || symbole2 == symbole3) {
            return true;
        }
        return false;
    }

    public boolean EstTroisPareil() {
        if (symbole1 == symbole2 && symbole2 == symbole3) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "=== MACHINE À SOUS ===\n" + "[" + this.getSymbole1().toString() + "]" + "["
                + this.getSymbole2().toString() + "]" + "[" + this.getSymbole3().toString() + "]";
    }

    public void spin() {
        this.symbole1 = getRandomSymbole();
        this.symbole2 = getRandomSymbole();
        this.symbole3 = getRandomSymbole();
    }

    public void play(Player player) {
        boolean end = false;
        double gain = 0;

        while (end || 5 > player.getMonaie().getMontant()) {
            spin();
            player.getMonaie().AppliquerMalus(5);
            Intro.afficher_Txt("./resources/SlotMachine.txt");
            if (EstTroisPareil()) {
                System.out.println("Félicitations ! Vous avez gagné le jackpot avec trois symboles identiques : "
                        + symbole1.toString());
                gain = gain + symbole1.getGain3();
                System.out.println("Vous gagnez " + gain + " € !");
                player.getMonaie().AppliquerBonus(gain);
                end = true;
            } else if (EstDeuxPareil()) {
                System.out.println("Bravo ! Vous avez gagné avec deux symboles identiques.");
                if (symbole1 == symbole2 || symbole1 == symbole3) {
                    gain = gain + symbole1.getGain2();
                } else {
                    gain = gain + symbole2.getGain2();
                }
                System.out.println("Vous gagnez " + gain + " € !");
                player.getMonaie().AppliquerBonus(gain);
                end = true;
            } else {
                System.out.println("Dommage, vous n'avez pas gagné cette fois. Essayez encore !");
                System.out.println("Il vous reste " + player.getMonaie().getMontant() + " €.");
                if (player.getMonaie().getMontant() < 5) {
                    System.out.println("Vous n'avez plus assez d'argent pour continuer à jouer.");
                    end = true;
                } else {
                    System.out.println("apuyez sur espace pour rejouer ou tapez 'q' pour quitter.");
                    Scanner scanner = new Scanner(System.in);
                    String input = scanner.nextLine();
                    if (input.equalsIgnoreCase("q")) {
                        end = true;
                    } else {
                        end = false;
                    }
                }
            }
        }

    }

    public static void main(String[] args) {
        Player player = new Player("John");
        SlotMachine slotMachine = new SlotMachine();
        slotMachine.play(player);
    }

}
