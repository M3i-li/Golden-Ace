package main;

public abstract class Jeu {

    Player player;

    void retirer_argent(double mise) {
        player.solde.retirerSolde(mise);
    }

    void ajout_argent(double mise) {
        player.solde.ajouterSolde(mise);
    }

    public void gain(double mise) {
        player.solde.ajouterSolde(mise);
    }

    // void ajout_xp();

}
