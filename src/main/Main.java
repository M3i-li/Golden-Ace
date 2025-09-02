package main;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> listChoix = new ArrayList<String>();

        listChoix.add("Mastermind");
        listChoix.add("Roulette");
        listChoix.add("Machines à Sous");
        // TODO: autres jeux a rajouter

        String choix = listChoix.get(0); // choix par defaut
        boolean choixValide = false;

        char inputCase;

        while (!choixValide) {
            ScreenGestion.clearScreen();
            afficherTouches();
            afficherChoix(listChoix, choix);

            // avoir le choix
            inputCase = getinputCase(); // input pour changer de case (donc de choix de jeu)

            // monter dans la liste
            if (inputCase == 'z' && listChoix.indexOf(choix) > 0) {
                choix = listChoix.get(listChoix.indexOf(choix) - 1);
            }
            // descendre dans la liste
            else if (inputCase == 's' && listChoix.indexOf(choix) < listChoix.size() - 1) {
                choix = listChoix.get(listChoix.indexOf(choix) + 1);
            }
            // valider le choix
            else if (inputCase == 'x') {
                if (choix.equals("Mastermind")) {
                    choixValide = true;
                    Mastermind game = new Mastermind();
                    game.play();
                }
                // else if (choix.equals("Roulette")) { TODO: implementer roulette
                // choixValide = true;
                // Roulette game = new Roulette();
                // game.play();
                // }
                // else if (choix.equals("Machines à Sous")) { TODO: implementer machine a sous
                // choixValide = true;
                // SlotMachine game = new SlotMachine();
                // game.play();
                // }
                else {
                    System.out.println("Blackjack n'est pas encore implémenté.");
                }
            }
        }

<<<<<<< HEAD
        
        // TODO: lancer le jeu choisi
        System.out.println("Vous avez choisi : " + choix);
        if(choix.equals("Mastermind")){
            Start.clear();
            Mastermind md = new Mastermind(joueur);
            md.play();
        }else if (choix.equals("Roulette")){
            Start.clear();
            Roulette r = new Roulette(joueur);
            r.play();
        }
=======
    }

    public static void afficherTouches() {
        System.out.println("\n");
        System.out.println("\tmonter : z | descendre : s | valider : x");
>>>>>>> 96fa6eb (arretez de me marabouter mes fichiers)
    }

    public static char getinputCase() {

        char choix = ' ';
        System.out.println("\tAppuyez sur 'z' pour monter, 's' pour descendre, 'x' pour valider.\n");

        while (choix != 'z' &&
                choix != 's' &&
                choix != 'x') {

            try {
                choix = (char) System.in.read();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return choix;
    }

    public static String boxString(String str, int taille) {
        String temp = "";
        String topBorder = "";
        for (int i = 0; i < taille + 4; i++) { // +4 pour les bords et les espaces
            topBorder += "-";
        }

        temp += '\t' + topBorder + "\n";
        temp += '\t' + borderString(str, taille) + "\n";
        temp += '\t' + topBorder + "\n";

        return temp;
    }

    public static String borderString(String str, int taille) {
        String temp = "";
        int tEspaces = taille - str.length(); // taille totale des escpaces à rajouter

        temp += "| ";
        for (int i = 0; i < tEspaces / 2; i++) {
            temp += " ";
        }
        temp += str;
        for (int i = 0; i < tEspaces / 2; i++) {
            temp += " ";
        }
        if ((taille - str.length()) % 2 != 0) { // ajuste la bordure de droite
            temp += " ";
        }
        temp += " |";

        return temp;
    }

    public static void afficherChoix(ArrayList<String> listChoix, String choixActuel) {
        int tailleMax = 0;
        for (String elt : listChoix) {
            if (elt.length() > tailleMax) {
                tailleMax = elt.length();
            }
        }

        System.out.println("\n\n");

        for (String choix : listChoix) {
            if (choix.equals(choixActuel)) {
                System.out.println(ScreenGestion.strJauneGras(boxString(choix, tailleMax)));
            } else {
                System.out.println(ScreenGestion.strJaune(boxString(choix, tailleMax)));
            }
        }
    }

}
