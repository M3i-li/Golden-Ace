package main;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
* La classe Mastermind gère le fonctionnement du jeu Mastermind.
 * Elle permet de générer une combinaison secrète, de vérifier les propositions du joueur
 * et de retourner le résultat sous forme de pions bien placés et mal placés.
 * <p>
 * Le but du jeu est de deviner la combinaison secrète en un nombre limité de tentatives.
 * </p>
*/

public class Mastermind {
    
    /**
     * Le code secret à deviner, représenté comme un tableau d'entiers.
     */
    private int[] code;

    /**
     * Le nombre de tentatives déjà effectuées par le joueur.
     */
    private int attempts;

    /**
     * Le nombre maximum de tentatives autorisées pour deviner le code.
     */
    private int max_attempts;

    /**
     * Indique si le joueur a résolu le code ou non.
     */
    private boolean isSolved;

    /**
     * La mise totale disponible pour le joueur au début de la partie.
     * Initialisée à 100.
     */
    private int miseTotale = 100;

    /**
     * La mise actuelle placée par le joueur pour une tentative.
     */
    private int mise;

    /**
     * Le gain obtenu par le joueur s'il réussit à deviner le code.
     */
    private int gain;


    /**
     * Génère un code secret aléatoire composé de 4 chiffres entre 1 et 9.
     * @return Un tableau d'entiers représentant le code secret.
     */
    public int[] generateCode() {
        code = new int[4];
        for (int i = 0; i < 4; i++) {
            code[i] = (int)(Math.random() * 9) + 1;
        }
        return code;
    }
    
    /**
     * Initialise une nouvelle partie de Mastermind en générant un nouveau code
     * et en réinitialisant le nombre de tentatives et l'état de résolution.
     */
    public Mastermind() {
        this.code=generateCode();
        attempts = 0;
        isSolved = false;
    }
    
    /**
     * Demande à l'utilisateur d'entrer un code à 4 chiffres et valide l'entrée.
     * @return Le code entré par l'utilisateur sous forme de chaîne de caractères.
     */
    public String returnUserCode() {
        try {
            System.out.println("entrez un code à 4 chiffres");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine();
            while(input.length() != 4 || !input.matches("[1-9]{4}")) {
                if(input.length() != 4) {
                    System.out.println("Merci d'entrez un code à 4 chiffres");
                    input = scanner.nextLine();
                }
                else if(!input.matches("[1-9]{4}")){
                    System.out.println("Merci d'entrez un code à 4 chiffres entre 1 et 9");
                    input = scanner.nextLine();
                }
            }
            attempts++;
            scanner.close();

            return input;
        } catch (Exception e){
            System.out.println("Veuillez entrer un code correct");
            return "";
        }
    }

    /**
     * Convertit un tableau d'entiers en une chaîne de caractères.
     * @param array Le tableau d'entiers à convertir.
     * @return Une chaîne de caractères représentant les entiers du tableau.
     */
    public String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num);
        }
        return sb.toString();
    }

    /* Fonction qui permet de vérifeier si une lettre est bien placée
     * @param codeUser le code entré par l'utilisateur
     * @return le nombre de lettres bien placées
    */
    public int bonnePlaceLettre(String userCode) {
    String[] arrayCodeUser = userCode.split("");
    String[] arrayCodeBot = arrayToString(code).split("");
    String[] casesCouleur = new String[]{"🟥","🟥","🟥","🟥"};
    boolean[] bienPlaces = new boolean[4]; // Pour éviter de compter 2 fois
    boolean[] utiliseDansBot = new boolean[4]; // Pour le repérage jaune
    int nbBienPlaces = 0;

    // Étape 1 : Vérifier les bien placés (verts)
    for (int i = 0; i < code.length; i++) {
        if (arrayCodeBot[i].equals(arrayCodeUser[i])) {
            casesCouleur[i] = "🟩";
            bienPlaces[i] = true;
            utiliseDansBot[i] = true;
            nbBienPlaces++;
        }
    }

    // Étape 2 : Vérifier les mal placés (jaunes)
    for (int i = 0; i < code.length; i++) {
        if (!"🟩".equals(casesCouleur[i])) {
            for (int j = 0; j < code.length; j++) {
                if (!bienPlaces[j] && !utiliseDansBot[j] && arrayCodeUser[i].equals(arrayCodeBot[j])) {
                    casesCouleur[i] = "🟨";
                    utiliseDansBot[j] = true;
                    break;
                }
            }
        }
    }

    // Afficher les couleurs
    for (String c : casesCouleur) {
        System.out.print(c);
    }

    System.out.println(); // Pour un retour à la ligne après l'affichage
    return nbBienPlaces;
}

    /**
     * Gère le déroulement d'une partie de Mastermind, y compris la gestion des mises,
     * des tentatives et de l'affichage des résultats.
     */
    public void play() {
        try{
            System.out.println("Combien voulez-vous miser ?");
            Scanner scanner = new Scanner(System.in);
            int input = scanner.nextInt();
            scanner.close();
            if (input <= miseTotale){
                mise = input;
            } else {
                throw new IllegalArgumentException("La mise jouée doit être inférieure ou égale à votre mise totale. Pour rappel, votre mise totale est de: "+ miseTotale+ " €");
            }
            
        } catch (IllegalArgumentException e){
            System.out.println(e);
        }
        
        try{
            System.out.println("Combien de tentatives voulez-vous faire ?(1/5/10)");
            Scanner scanner = new Scanner(System.in);
            int input = scanner.nextInt();
            scanner.close();

            if (input == 1 || input == 5 || input == 10){
                max_attempts = input;
            } else {
                max_attempts = 5; 
                throw new IllegalArgumentException("Le nombre de tentatives doit être 1, 5 ou 10.");

            }
        } catch (IllegalArgumentException e){
            System.out.println(e);
        }
        
        String codeUser = "";
        while (attempts < max_attempts && !isSolved) {
            codeUser = returnUserCode();
            System.out.println("Chiffres bien placés: " + bonnePlaceLettre(codeUser));
            System.out.println("Tentative " + attempts + ": " + codeUser);
            if (codeUser.equals(arrayToString(code))) {
                isSolved = true;
                System.out.println("Félicitations! Vous avez trouvé le code.");
                if(attempts == 1){
                    gain = mise * 10;
                } else if (attempts <= 5){
                    gain = mise * 5;
                } else {
                    gain = mise;
                }
                //Joueur.addArgent(gain);
            } else {
                System.out.println("Code incorrect. Essayez encore.");
            }
        }
        System.out.println("Le code était: " + arrayToString(code));

    }
    public static void main(String[] args) {
        
        Mastermind game = new Mastermind();
        game.play();
    }
}
