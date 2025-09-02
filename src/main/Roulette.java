package main;

import java.util.*;

public class Roulette extends Jeu{
    private static final int[] NUMBERS = new int[37]; // 0 à 36
    private static final Map<Integer, String> COLORS = new HashMap<>();
    private Random random;
    private int nombre;
    private double mise;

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

    public Roulette(Player player) {
        this.random = new Random();
        this.player = player;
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
    public void tirage() {
        int result = spin();
        result = 10;
        String color = getColor(result);
        System.out.println("La bille est tombée sur " + result);
        if(result==nombre){
            this.gain(mise*3);
            System.out.println("Vous avez gagnez "+mise*2+"€ !\n Nouveau Solde :"+ player.getSolde());
        }else{
            System.out.println("Dommage vous avez perdu, il vous reste "+ player.getSolde());
        }
    }


    public void bet() {
        Scanner scanner = new Scanner(System.in);
    
        System.out.println("Sur quelle case veux-tu miser ?");
        nombre = scanner.nextInt();
    
        boolean miseValide = false;
    
        // Boucle de re-essai jusqu'à avoir une mise correcte
        while (!miseValide) {
            System.out.println("Combien d'argent voulez-vous miser ?");
            System.out.println("Mise acutel : "+mise+", Solde Actuel :"+player.getSolde());
            mise = scanner.nextInt();
    
            if (mise <= 0) {
                System.out.println("La mise doit être un nombre positif !");
            } else if (!perte(mise)) {
                System.out.println("Tu n'as pas assez d'argent !");
            } else {
                miseValide = true; // sortie de la boucle
            }
        }
        this.perte(mise);
    
        System.out.println("Mise acceptée : " + mise + "€ sur le numéro " + nombre);
    }

    public void play(){
        this.bet();
        this.tirage();
    }

    public static void main(String[] args) {
        Player player = new Player("test");
        Roulette r = new Roulette(player);
        r.play();
    }
}

/* TO-DO list & Idée : 
 * Pouvoir faire plusieurs mises lors d'un spin 
 * Pouvoir faire toutes les mises possibles comme une vrai roulette
*/