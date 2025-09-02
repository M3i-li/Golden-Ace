package main;

public class ScreenGestion {
    public static String strJaune(String str) {
        return "\33[33m" + str + "\33[0m";
    }

    public static String strJauneGras(String str) {
        return "\33[1;33m" + str + "\33[0m";
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
