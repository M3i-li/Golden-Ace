package main;

import java.util.*;

public class Roulette {
    private static final int[] NUMBERS = new int[37]; // 0 à 36
    private static final Map<Integer, String> COLORS = new HashMap<>();
    private int monnaie = 100;
    private Random random;
    private int nombre;
    private int mise;

    static {
        // Remplir la roulette
        for (int i = 0; i <= 36; i++) {
            NUMBERS[i] = i;
        }

        // Définir les couleurs (rouge/noir selon la vraie roulette européenne)
        // Le 0 est vert
        COLORS.put(0, "Vert");

        int[] rouges = {1,3,5,7,9,12,14,16,18,19,21,23,25,27,30,32,34,36};
        for (int r : rouges) {
            COLORS.put(r, "Rouge");
        }

        for (int i = 1; i <= 36; i++) {
            COLORS.putIfAbsent(i, "Noir");
        }
    }

    public Roulette() {
        this.random = new Random();
    }

    /** Lance la roulette et retourne le numéro tiré */
    public int spin() {
        int index = random.nextInt(NUMBERS.length); // tirage de 0 à 36
        return NUMBERS[index];
    }

    /** Retourne la couleur du numéro */
    public String getColor(int number) {
        return COLORS.getOrDefault(number, "Inconnu");
    }

    /** Simule un tirage complet */
    public void play() {
        int result = spin();
        String color = getColor(result);
        System.out.println("La bille est tombée sur " + result);
        if(result==nombre){
            System.out.println("Vous avez gagnez la somme de "+mise*1.5+"!");
        }else{
            System.out.println("Dommage vous avez perdu, il vous reste "+monnaie);
        }
    }


    public void bet() {
        Scanner scanner = new Scanner(System.in); // un seul scanner
    
        System.out.println("Sur quelle case veux-tu miser ?");
        int nombre = scanner.nextInt();
    
        int mise = 0;
        boolean miseValide = false;
    
        // Boucle de re-essai jusqu'à avoir une mise correcte
        while (!miseValide) {
            System.out.println("Combien d'argent voulez-vous miser ? (Solde : " + monnaie + "€)");
            mise = scanner.nextInt();
    
            if (mise <= 0) {
                System.out.println("La mise doit être un nombre positif !");
            } else if (mise > monnaie) {
                System.out.println("Tu n'as pas assez d'argent !");
            } else {
                miseValide = true; // sortie de la boucle
            }
        }

        scanner.close();  // fermer le scanner une fois pour toutes
    
        // Retirer la mise du solde
        monnaie -= mise;
    
        System.out.println("Mise acceptée : " + mise + "€ sur le numéro " + nombre);
    }

    public static void main(String[] args) {
        Roulette roulette = new Roulette();
        roulette.bet();
        roulette.play();
    }
}