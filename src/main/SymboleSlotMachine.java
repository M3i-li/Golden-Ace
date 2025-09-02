package main;

public enum SymboleSlotMachine {
    CHERRY("🍒", 2, 5),
    LEMON("🍋", 5, 10),
    BELL("🔔", 10, 20),
    STAR("⭐", 20, 40),
    CLOVER("🍀", 40, 80),
    SEVEN("7️⃣", 100, 250);

    private final String emoji;
    private final int multi2;
    private final int multi3;

    SymboleSlotMachine(String emoji, int multi2, int multi3) {
        this.emoji = emoji;
        this.multi2 = multi2;
        this.multi3 = multi3;
    }

    public String getEmoji() {
        return emoji;
    }

    public int getMulti2() {
        return multi2;
    }

    public int getMulti3() {
        return multi3;
    }

    @Override
    public String toString() {
        return emoji;
    }
}
