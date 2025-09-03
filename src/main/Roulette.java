package main;

import java.util.*;

public class Roulette extends Jeu{
    private static final int[] NUMBERS = new int[37]; // 0 à 36
    private static final Map<Integer, String> COLORS = new HashMap<>();
    private Random random;
    private int nombre;
    private double[] mise = new double[50];
    private int idxMise=0;
    private int miseTotal;
    Scanner scanner = new Scanner(System.in);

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

    public boolean bonneMise(double mise,int min,int max){
        return mise>=min && mise<=max;
    }

    public void bet() {
        boolean miseOK = false;
        int nombreTemp;
        int miseTemp;
        int answer = 0;

        ScreenGestion.clearScreen();
        System.out.println("Vous voici à la ROULETTEE !!! \nLes régles sont simple, selectionnez un numero en 0 et 36. \nSi vous gagnez, vous remportez 36x votre mise !!!");

        while(!miseOK && idxMise<40){
            System.out.println("Quelle(s) case(s) souhaitez vous miser ?");
            nombreTemp= scanner.nextInt();
            if(!bonneMise(nombreTemp,0,36)){
                while(!bonneMise(nombreTemp,0,36)){
                    System.out.println("Choix invalide... ");
                    System.out.println("Merci de le refaire.");
                    nombreTemp = scanner.nextInt();
                }
            }
            System.out.println("Super, à présent combien souhaitez vous miser ? (Solde actuel : "+ player.getSolde() +" )");
            miseTemp = scanner.nextInt();
            if(miseTemp<player.solde.getSolde() || miseTemp>0){
                player.solde.retirerSolde(miseTemp);
            }else{
                while(miseTemp<player.solde.getSolde() || miseTemp>0){
                    System.out.println("Choix invalide... ");
                    System.out.println("Merci de le refaire.");
                    nombreTemp = scanner.nextInt();
                }
            }
            mise[idxMise]=miseTemp;
            miseTotal+=miseTemp;
            idxMise+=1;
            System.out.println("Très bien vous venez de miser "+miseTemp+" sur le "+nombreTemp);
            System.out.println("Souhaitez vous miser sur un autre numero ? (Solde actuel : "+ player.getSolde() +"\n[1] Oui\n[2] Non");
            answer = scanner.nextInt();
            if(!bonneMise(answer, 1, 2)){
                while(!bonneMise(answer, 1, 2)){
                    System.out.println("Choix invalide...");
                    System.out.println("Merci de le refaire.");
                    answer = scanner.nextInt();
                }
            }else if(answer == 2){
                miseOK=true;
            }

            
        }

        ScreenGestion.clearScreen();
    }

    /** Simule un tirage complet */
    public void tirage() {
        int result = spin();
        result = 10;
        String color = getColor(result);
        System.out.println("La bille est tombée sur " + result);
        if(result==nombre){
            this.gain(mise[idxMise]*3);
            System.out.println("Vous avez gagnez "+mise[idxMise]*2+"€ !\n Nouveau Solde :"+ player.getSolde());
        }else{
            System.out.println("Il vous reste "+ player.getSolde());
        }
    }

    public void play(){
        this.bet();
        this.tirage();
    }

    public static void main(String[] args) {
        Player player = new Player("test");
        Roulette r = new Roulette(player);
        r.play();
        Start.retourMenuPrincipal(player);
    }
}

/* TO-DO list & Idée : 
 * Pouvoir faire plusieurs mises lors d'un spin 
 * Pouvoir faire toutes les mises possibles comme une vrai roulette
*/