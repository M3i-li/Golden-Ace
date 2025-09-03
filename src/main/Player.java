package main;

import java.util.Scanner;

public class Player {

    private String name;
    protected Argent solde;
    private Scanner scanner = new Scanner(System.in);

    public Player(String name) {
        this.name = name;
        this.solde = new Argent();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Argent getSolde() {
        return this.solde;
    }

    public void menu(){
        ScreenGestion.printTmp("[1] Changer votre nom\n[2] Retour menu principal");
        int choix = scanner.nextInt();
        if(choix != 1 && choix != 2) {
            while (choix != 1 && choix != 2) {
                choix = scanner.nextInt();
            }
        }else if(choix == 1){
            ScreenGestion.clearScreen();
            ScreenGestion.printTmp("Veuillez entrer votre nouveau nom");
            String newNom = scanner.next();
            this.setName(newNom);
            ScreenGestion.clearScreen();
            this.affichageStats();
            Start.retourMenuPrincipal(this);
        }else{
            Start.retourMenuPrincipal(this);
        }
    }

    public void affichageStats(){
        ScreenGestion.printTmp("Voici votre profil :");
        ScreenGestion.printTmp("Nom : "+this.getName()+"\nSolde : "+this.getSolde());
    }

    public static void main(String[] args) {
        Player player = new Player("test");
        player.affichageStats();
        player.menu();
    }

}

