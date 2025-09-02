package main;

public class Player {

    private String name;
    protected Argent solde;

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

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", argent=" + solde +
                '}';
    }

}
