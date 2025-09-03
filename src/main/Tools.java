package main;

import java.util.Scanner;

public class Tools {
    /**
     * Convertit un tableau d'entiers en une chaîne de caractères.
     * @param array Le tableau d'entiers à convertir.
     * @return Une chaîne de caractères représentant les entiers du tableau.
     */
    public static String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num);
        }
        return sb.toString();
    }

    public static String tailleEntreeUser (int taille, String message, String messageErreur) {
        String input;
        try {
            System.out.println(message);
            Scanner scanner = new Scanner(System.in);
            input = scanner.nextLine();
            while (input.length() > taille || input.length()== 0) {
                System.out.println(messageErreur);
                input = scanner.nextLine();

            }
            scanner.close();
        } catch (Exception e){
            System.out.println("Veuillez entrer un code correct");
            return "";

        }

        return input;
    }

    public static String intervalleEntreeUser (int debut, int fin, String message, String messageErreur) {
        String input = "";
        boolean valide = false;
        Scanner scanner = new Scanner(System.in);
        while (!valide) {
            valide = true;
            System.out.println(message);
            input = scanner.nextLine();
            if (input.length() != 1) {
                System.out.println("veuillez n'entrer qu'un seul caractère");
                valide = false;

            }
            if (input.charAt(0) < (char) ('0' + debut) && input.charAt(0) > (char) ('0' + fin)) {
                System.out.println("veuillez n'entrer qu'un caractère compris entre" + debut + "et" + fin);
                valide = false;
            }
        }
        scanner.close();
        return input;
    }


}
