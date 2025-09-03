package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SlotMachine {

    private SymboleSlotMachineRoueUn symbole1;
    private SymboleSlotMachineRoueDeux symbole2;
    private SymboleSlotMachineRoueTrois symbole3;

    public SlotMachine() {
        this.symbole1 = getRandomSymbole1();
        this.symbole2 = getRandomSymbole2();
        this.symbole3 = getRandomSymbole3();
    }

    public SymboleSlotMachineRoueUn getSymbole1() {
        return symbole1;
    }

    public void setSymbole1(SymboleSlotMachineRoueUn symbole1) {
        this.symbole1 = symbole1;
    }

    public SymboleSlotMachineRoueDeux getSymbole2() {
        return symbole2;
    }

    public void setSymbole2(SymboleSlotMachineRoueDeux symbole2) {
        this.symbole2 = symbole2;
    }

    public SymboleSlotMachineRoueTrois getSymbole3() {
        return symbole3;
    }

    public void setSymbole3(SymboleSlotMachineRoueTrois symbole3) {
        this.symbole3 = symbole3;
    }

    public List<SymboleSlotMachineRoueUn> getShuffledSymboles1() {
        List<SymboleSlotMachineRoueUn> symbolesList = new ArrayList<>(Arrays.asList(SymboleSlotMachineRoueUn.values()));
        Collections.shuffle(symbolesList);

        return symbolesList;
    }

    public List<SymboleSlotMachineRoueDeux> getShuffledSymboles2() {
        List<SymboleSlotMachineRoueDeux> symbolesList = new ArrayList<>(
                Arrays.asList(SymboleSlotMachineRoueDeux.values()));
        Collections.shuffle(symbolesList);

        return symbolesList;
    }

    public List<SymboleSlotMachineRoueTrois> getShuffledSymboles3() {
        List<SymboleSlotMachineRoueTrois> symbolesList = new ArrayList<>(
                Arrays.asList(SymboleSlotMachineRoueTrois.values()));
        Collections.shuffle(symbolesList);

        return symbolesList;
    }

    public SymboleSlotMachineRoueUn getRandomSymbole1() {
        int randomIndex = (int) (Math.random() * SymboleSlotMachineRoueUn.values().length);

        SymboleSlotMachineRoueUn symbole = getShuffledSymboles1().get(randomIndex);
        return symbole;
    }

    public SymboleSlotMachineRoueDeux getRandomSymbole2() {
        int randomIndex = (int) (Math.random() * SymboleSlotMachineRoueUn.values().length);

        SymboleSlotMachineRoueDeux symbole = getShuffledSymboles2().get(randomIndex);
        return symbole;
    }

    public SymboleSlotMachineRoueTrois getRandomSymbole3() {
        int randomIndex = (int) (Math.random() * SymboleSlotMachineRoueUn.values().length);

        SymboleSlotMachineRoueTrois symbole = getShuffledSymboles3().get(randomIndex);
        return symbole;
    }

    public boolean EstDeuxPareil() {
        if (this.getSymbole1().getId() == this.getSymbole2().getId()
                || this.getSymbole1().getId() == this.getSymbole3().getId()
                || this.getSymbole2().getId() == this.getSymbole3().getId()) {
            return true;
        }
        return false;
    }

    public boolean EstTroisPareil() {
        if (this.getSymbole1().getId() == this.getSymbole2().getId()
                && this.getSymbole2().getId() == this.getSymbole3().getId()) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "=== MACHINE À SOUS ===\n" + "[  " + this.getSymbole1().toString() + "  ]" + "[  "
                + this.getSymbole2().toString() + "  ]" + "[  " + this.getSymbole3().toString() + "  ]";
    }

    public void spin() {
        this.symbole1 = getRandomSymbole1();
        this.symbole2 = getRandomSymbole2();
        this.symbole3 = getRandomSymbole3();
    }

    public void spinInterface() {
        Start.clear();
        for (int i = 1; i < 6; i++) {
            Start.afficher_Txt("machine_a_sous/slotMachine" + i + ".txt");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Start.clear();
        }
        for (int i = 5; i > 0; i--) {
            Start.afficher_Txt("machine_a_sous/slotMachine" + i + ".txt");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Start.clear();
        }
    }

    public double changerMise(Player player, double miseTotale) {
        double mise = 0;
        try {
            System.out.println("Votre mise totale est de : " + miseTotale + " €.");
            System.out.println("Combien voulez-vous miser ?");
            Scanner scanner = new Scanner(System.in);
            int input = scanner.nextInt();
            if (input <= miseTotale) {
                mise = input;
            } else {
                throw new IllegalArgumentException(
                        "La mise jouée doit être inférieure ou égale à votre mise totale. Pour rappel, votre mise totale est de: "
                                + miseTotale + " €");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e);
        }
        return mise;
    }

    public void play(Player player) {
        Start.clear();

        boolean end = false;
        double gain = 0;
        Scanner scanner = new Scanner(System.in);
        double miseTotale = player.getSolde().getSolde();
        double mise = changerMise(player, miseTotale);

        while (!end && mise <= player.getSolde().getSolde()) {
            Start.clear();
            spin();
            spinInterface();
            gain = 0;
            player.getSolde().AppliquerMalus(mise);
            System.out.println(this.toString());

            if (EstTroisPareil()) {
                System.out.println("Félicitations ! Vous avez gagné le jackpot avec trois symboles identiques : "
                        + symbole1.toString());
                gain = mise * symbole1.getMulti3();
                System.out.println("Vous gagnez " + gain + " € !");
                player.getSolde().AppliquerBonus(gain);

                System.out.println("Il vous reste " + player.getSolde().getSolde() + " €.");
                System.out.println("Votre mise est de : " + mise + " €.");

                System.out.println(
                        "appuyez sur Entrée pour rejouer, tapez 'q' pour quitter ou tapez 'm' pour changer de mise.");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("q")) {
                    end = true;
                } else {
                    end = false;
                }
                if (input.equalsIgnoreCase("m")) {
                    mise = changerMise(player, miseTotale);
                }

            } else if (EstDeuxPareil()) {
                System.out.println("Bravo ! Vous avez gagné avec deux symboles identiques.");
                if (this.getSymbole1().getId() == this.getSymbole2().getId()
                        || this.getSymbole1().getId() == this.getSymbole3().getId()) {
                    gain = mise * symbole1.getMulti2();
                } else {
                    gain = mise * symbole2.getMulti2();
                }
                System.out.println("Vous gagnez " + gain + " € !");
                player.getSolde().AppliquerBonus(gain);

                System.out.println("Il vous reste " + player.getSolde().getSolde() + " €.");
                System.out.println("Votre mise est de : " + mise + " €.");

                System.out.println(
                        "appuyez sur Entrée pour rejouer, tapez 'q' pour quitter ou tapez 'm' pour changer de mise.");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("q")) {
                    end = true;
                } else {
                    end = false;
                }
                if (input.equalsIgnoreCase("m")) {
                    mise = changerMise(player, miseTotale);
                }

            } else {
                System.out.println("Dommage, vous n'avez pas gagné cette fois. Essayez encore !");
                System.out.println("Il vous reste " + player.getSolde().getSolde() + " €.");
                System.out.println("Votre mise est de : " + mise + " €.");
                if (player.getSolde().getSolde() < mise) {
                    System.out.println("Vous n'avez plus assez d'argent pour continuer à jouer.");
                    end = true;
                } else {
                    System.out.println(
                            "appuyez sur Entrée pour rejouer, tapez 'q' pour quitter ou tapez 'm' pour changer de mise.");
                    String input = scanner.nextLine();
                    if (input.equalsIgnoreCase("q")) {
                        end = true;
                    } else {
                        end = false;
                    }
                    if (input.equalsIgnoreCase("m")) {
                        mise = changerMise(player, miseTotale);
                    }
                }
            }

            if (player.getSolde().getSolde() <= 0.0) {
                System.out.println("Vous n'avez plus d'argent pour continuer à jouer. Fin du jeu.");
                end = true;
            }
        }
        scanner.close();
        Start.retourMenuPrincipal(player);

    }

    public static void main(String[] args) {
        Player player = new Player("John");
        SlotMachine slotMachine = new SlotMachine();
        slotMachine.play(player);
    }

}