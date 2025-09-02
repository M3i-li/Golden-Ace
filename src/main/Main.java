package main;

public class Main {
    public static void main(String[] args) {

        Start start = new Start();
        start.afficher_Menu();
        Start.choixMenu = start.demander_Choix();
        ScreenGestion.clearScreen();
        start.chargement();
        start.choix_selectionner();
        
    }
}
