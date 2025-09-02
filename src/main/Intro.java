package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Intro {

    private Scanner sc = new Scanner(System.in);
    private final static String PATH = "resources/";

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

    public void choix_selectionner(){
        int choix = demmander_Choix();

    }

    public void afficher_Txt(String fileName){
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


}


