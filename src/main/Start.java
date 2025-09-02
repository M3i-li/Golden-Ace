
package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Start {
    private static Player player;
    private Scanner sc = new Scanner(System.in);
    private final static String PATH = "src/resources/";

    public void printTmp(String texte) {
        printTmpSansLn(texte);
        System.out.println();
    }

        public void printTmpSansLn(String texte) {
        for (int i = 0; i < texte.length(); i++) {
            System.out.print(texte.charAt(i));
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public void afficher_Menu(){
        clear();
        
        //Ajout de décort et logo 
        printTmp("Bienvenue au Golden Ace");
        printTmp("Que souhaitez vous faire :");
        printTmp("1- Commencer une partie");
        printTmp("2- Reprendre une partie");
        printTmp("3- Crédits");
        printTmp("4- Quitter le jeu");
        System.out.println();
    }

    public int demmander_Choix(){
    int choix = -1;
        while(true){
            printTmpSansLn("Votre choix : ");
            if(sc.hasNextInt()){
                choix = sc.nextInt();
                if(choix >= 1 && choix <=4){
                    return choix;
                } else{
                    System.out.println("Veuillez entrez un nombre entre 1 et 4 !");
                }
            } else{
                System.out.println("Veuillez saisir un chiffre parmis ceux disponible");
                sc.next();
            }
        }
    }

    public void chargement(){
        String texte = ".....";
        for (int i = 0; i < texte.length(); i++) {
            System.out.print(texte.charAt(i));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void clear() {
        try {
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public static void loading(){
        clear();
        for (int i = 1; i < 6; i++) {
            afficher_Txt("loading" + i + ".txt");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            clear();
        }
    }

    public void choix_selectionner(){
        int choix = demmander_Choix();
        switch(choix){
            case 1:
                printTmpSansLn("Lancement d'une nouvelle partie");
                try{
                    Thread.sleep(500);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
                loading();
                clear();
                afficher_TxtTmp("introduction.txt");
                printTmp("Appuyez sur Entrée pour continuer...");
                sc.nextLine();
                sc.nextLine();
                //Création du joueur
                clear();
                printTmp("Entrez votre nom");
                String n = sc.nextLine();
                player = new Player(n);
                Main m = new Main(player);
                m.main(new String[]{});
                break;
            case 2:
                printTmpSansLn("Chargement d'une sauvegarde en cour");
                chargement();
                break;
            case 3:
                afficher_Txt("credits.txt");
                break;
            case 4:
                printTmpSansLn("Merci d'avoir joué ! A bientôt.");
                break;
        }
    }

    public static void afficher_Txt(String fileName){
        try(BufferedReader br = new BufferedReader(new FileReader(PATH + fileName))){
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch(IOException e){
            System.out.println("Impossible d'ouvrir le fichier " + fileName + "... Veuillez vérifier !");
            e.printStackTrace();
        }
    }

    public void afficher_TxtTmp(String fileName){
        try(BufferedReader br = new BufferedReader(new FileReader(PATH + fileName))){
            String line;
            while((line = br.readLine()) != null){
                printTmp(line);
            }
        } catch(IOException e){
            System.out.println("Impossible d'ouvrir le fichier " + fileName + "... Veuillez vérifier !");
            e.printStackTrace();
        }
    }

}

