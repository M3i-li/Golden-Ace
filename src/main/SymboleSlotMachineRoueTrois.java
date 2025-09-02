package main;

public enum SymboleSlotMachineRoueTrois {
    CHERRY1("🍒", 2, 5, 1),
    CHERRY2("🍒", 2, 5, 1),
    CHERRY3("🍒", 2, 5, 1),
    CHERRY4("🍒", 2, 5, 1),
    CHERRY5("🍒", 2, 5, 1),
    CHERRY6("🍒", 2, 5, 1),

    LEMON1("🍋", 5, 10, 2),
    LEMON2("🍋", 5, 10, 2),
    LEMON3("🍋", 5, 10, 2),
    LEMON4("🍋", 5, 10, 2),

    BELL1("🔔", 10, 20, 3),
    BELL2("🔔", 10, 20, 3),
    BELL3("🔔", 10, 20, 3),
    BELL4("🔔", 10, 20, 3),

    STAR1("⭐", 20, 40, 4),
    STAR2("⭐", 20, 40, 4),
    STAR3("⭐", 20, 40, 4),

    CLOVER1("🍀", 40, 80, 5),
    CLOVER2("🍀", 40, 80, 5),

    SEVEN("7️⃣", 100, 250, 6);

    private final String emoji;
    private final int multi2;
    private final int multi3;
    private final int id;

    SymboleSlotMachineRoueTrois(String emoji, int multi2, int multi3, int id) {
        this.emoji = emoji;
        this.multi2 = multi2;
        this.multi3 = multi3;
        this.id = id;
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

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return emoji;
    }
}
