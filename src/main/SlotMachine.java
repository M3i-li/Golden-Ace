package main;

public class SlotMachine {

    private SymboleSlotMachine symbole1;
    private SymboleSlotMachine symbole2;
    private SymboleSlotMachine symbole3;

    public SlotMachine() {
        this.symbole1 = getRandomSymbole();
        this.symbole2 = getRandomSymbole();
        this.symbole3 = getRandomSymbole();
    }

    public SymboleSlotMachine getSymbole1() {
        return symbole1;
    }

    public void setSymbole1(SymboleSlotMachine symbole1) {
        this.symbole1 = symbole1;
    }

    public SymboleSlotMachine getSymbole2() {
        return symbole2;
    }

    public void setSymbole2(SymboleSlotMachine symbole2) {
        this.symbole2 = symbole2;
    }

    public SymboleSlotMachine getSymbole3() {
        return symbole3;
    }

    public void setSymbole3(SymboleSlotMachine symbole3) {
        this.symbole3 = symbole3;
    }

    public SymboleSlotMachine getRandomSymbole() {
        int randomIndex = (int) (Math.random() * SymboleSlotMachine.values().length);

        SymboleSlotMachine symbole = SymboleSlotMachine.values()[randomIndex];
        return symbole;
    }

    public boolean EstDeuxPareil() {
        if (symbole1 == symbole2 || symbole1 == symbole3 || symbole2 == symbole3) {
            return true;
        }
        return false;
    }

    public boolean EstTroisPareil() {
        if (symbole1 == symbole2 && symbole2 == symbole3) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "=== MACHINE À SOUS ===\n" + "[" + this.getSymbole1().toString() + "]" + "["
                + this.getSymbole2().toString() + "]" + "[" + this.getSymbole3().toString() + "]";
    }

}
