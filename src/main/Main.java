package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    /// le choix marche pas le scanner est cassé il boucle
    public static void main(String[] args) {
        ArrayList<String> listChoix = new ArrayList<String>();

        listChoix.add("Roulette");
        // autres jeux a rajouter

        String choix = listChoix.get(0); // choix par defaut
        boolean choixValide = false;

        char inputCase = getinputCase(); // input pour changer de case (donc de choix de jeu)

        while (!choixValide) {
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
                choixValide = true;
            }
        }

        // TODO: lancer le jeu choisi
        System.out.println("Vous avez choisi : " + choix);

    }

    public static char getinputCase() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Appuyez sur 'z' pour monter, 's' pour descendre, 'x' pour valider.");
        System.out.println("Votre choix : ");
        char choix = sc.next(".").charAt(0);

        while (choix != 'z' ||
                choix != 's' ||
                choix != 'x') {
            System.out.println("Votre choix : ");
            choix = sc.next(".").charAt(0);
        }

        sc.close();
        return choix;
    }

}
