package main;

import java.util.*;

public class Roulette extends Jeu{
    private static final int[] NUMBERS = new int[37]; // 0 à 36
    private static final Map<Integer, String> COLORS = new HashMap<>();
    private Random random;
    private double[] mise = new double[50];
    private String[] cases = new String[50];
    private int idxMise=0;
    private int miseTotal;
    private String[] misePossible = {
        // Numéros pleins
        "0", "1", "2", "3", "4", "5", "6", "7", "8", "9",
        "10", "11", "12", "13", "14", "15", "16", "17", "18",
        "19", "20", "21", "22", "23", "24", "25", "26", "27",
        "28", "29", "30", "31", "32", "33", "34", "35", "36",

        // Colonnes
        "Colonne 1", "Colonne 2", "Colonne 3",

        //Couleur
        "rouge","noir",

        // Douzaines
        "Première douzaine (1-12)", 
        "Deuxième douzaine (13-24)", 
        "Troisième douzaine (25-36)",

        // Chances simples
        "Pair", "Impair",
        "1r (1-18)", "Passe (19-36)"
    };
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

    public boolean bonneMise(String mise){
        for(String m:misePossible){
            if(m.equals(mise)){
                return true;
            }
        }
        return false;
    }

    public void bet() {
        boolean miseOK = false;
        String caseTemp;
        int miseTemp;
        String answer;

        while(!miseOK && idxMise<40){
            ScreenGestion.printTmp("Quelle(s) cases(s) souhaitez vous miser ?");
            caseTemp= scanner.next();
            if(!bonneMise(caseTemp)){
                while(!bonneMise(caseTemp)){
                    ScreenGestion.printTmp("Choix invalide... ");
                    ScreenGestion.printTmp("Merci de le refaire.");
                    caseTemp = scanner.next();
                }
            }
            cases[idxMise]=caseTemp;
            ScreenGestion.printTmp("Super, à présent combien souhaitez vous miser ? (Solde actuel : "+ player.getSolde() +" )");
            miseTemp = scanner.nextInt();
            if(miseTemp<player.solde.getSolde() && miseTemp>0){
                player.solde.retirerSolde(miseTemp);
            }else{
                while(miseTemp>player.solde.getSolde() || miseTemp<0){
                    ScreenGestion.printTmp("Choix invalide... ");
                    ScreenGestion.printTmp("Merci de le refaire.");
                    miseTemp = scanner.nextInt();
                }
            }
            mise[idxMise]=miseTemp;
            miseTotal+=miseTemp;
            ScreenGestion.printTmp("Très bien vous venez de miser "+miseTemp+"€ sur le "+cases[idxMise]);
            idxMise++;
            ScreenGestion.printTmp("Souhaitez vous miser sur un autre numero ? ( Solde actuel : "+ player.getSolde() +" )\n[1] Oui\n[2] Non");
            answer = scanner.next();
            if(!answer.equals("1") && !answer.equals("2")){
                while(!bonneMise(answer)){
                    ScreenGestion.printTmp("Choix invalide...");
                    ScreenGestion.printTmp("Merci de le refaire.");
                    answer = scanner.next();
                }
            }else if(answer.equals("2")){
                miseOK=true;
            }

            
        }
        ScreenGestion.clearScreen();
    }

    public boolean bonTirage(int numero,String mise){
        return true;
    }

    /** Simule un tirage complet */
    public void tirage() {
        int result = spin();
        result = 10;
        String castResult = ""+result;
        String color = getColor(result);
        ScreenGestion.printTmp("La bille est tombée sur " + result + " qui est de couleur "+getColor(result));
        for(int idx = 0; idx < idxMise; idx++){
            if((cases[idx].equalsIgnoreCase("rouge") && color.equals("Rouge")) || (cases[idx].equalsIgnoreCase("noir") && color.equals("Noir"))){
                player.solde.ajouterSolde(mise[idx]*2);
            }
            if(cases[idx].equals(castResult)){
                player.solde.ajouterSolde(mise[idx]*36);
            }
        }
        ScreenGestion.printTmp("Mise pendant votre tour : "+miseTotal+"€ \nSolde à jour : "+player.getSolde());
    }

    public void play(){
        ScreenGestion.clearScreen();
        ScreenGestion.printTmp("Vous voici à la ROULETTEE !!! \nLes régles sont simple, vous pouvez jouer sur un numéro en 0 et 36 et/ou une couleur ( Rouge ou Noir).\nRécompenses : Le bon numéro vous gagnez votre mise 36x et pour la couleur 2x votre mise ");
        this.bet();
        this.tirage();
        Start.retourMenuPrincipal(player);
        scanner.close();
    }

    public static void main(String[] args) {
        Player player = new Player("test");
        Roulette r = new Roulette(player);
        r.play();
    }
}

/* TO-DO list & Idée : 
 * ASCII
 * 
*/