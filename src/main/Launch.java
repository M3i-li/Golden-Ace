package main;
public class Launch {
    public static void main(String[] args){
        Intro intro = new Intro();
        intro.afficher_Menu();
        int choix = intro.demmander_Choix();
    }
    
}
