package main;

public enum SymboleSlotMachine {
    CHERRY("🍒", 10, 20),
    LEMON("🍋", 10, 20),
    BELL("🔔", 20, 40),
    STAR("⭐", 30, 60),
    CLOVER("🍀", 40, 80),
    SEVEN("7️⃣", 100, 200);

    private final String emoji;
    private final int gain2;
    private final int gain3;

    SymboleSlotMachine(String emoji, int gain2, int gain3) {
        this.emoji = emoji;
        this.gain2 = gain2;
        this.gain3 = gain3;
    }

    public String getEmoji() {
        return emoji;
    }

    public int getGain2() {
        return gain2;
    }

    public int getGain3() {
        return gain3;
    }

    @Override
    public String toString() {
        return emoji;
    }
}
