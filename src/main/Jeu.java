package main;

public abstract class Jeu {

    Player player;

<<<<<<< HEAD

    void retirer_argent(double mise){
        player.setMonaie(player.getMonaieDouble()-mise);
    }

    void ajout_argent(double mise){
        player.setMonaie(player.getMonaieDouble()+mise);
=======
    public double getSolde(){
        return player.solde.getSolde();
    }


    public boolean perte(double mise){
        return player.solde.retirerSolde(mise);
>>>>>>> 15c8f92 (Heritage Argent)
    }

    public void gain(double mise){
        player.solde.ajouterSolde(mise);
    }

    //void ajout_xp();

    
}
