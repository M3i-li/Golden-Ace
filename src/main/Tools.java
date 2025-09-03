package main;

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
}
