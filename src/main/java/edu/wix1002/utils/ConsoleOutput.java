package edu.wix1002.utils;

public class ConsoleOutput {

    private static final String RESET = "\u001B[0m";
    private static final String BLUE = "\u001B[34m";
    private static final String CYAN = "\u001B[36m";

    public static void title(String text) {
        String upper = text.toUpperCase();
        int padding = 10;
        int width = upper.length() + padding * 2;

        System.out.println("\n" + BLUE + "╔" + "═".repeat(width) + "╗");
        System.out.println("║" + " ".repeat(padding) + upper + " ".repeat(padding));
        System.out.println("╚" + "═".repeat(width) + "╝" + RESET);
    }

    public static void subtitle(String text) {
        System.out.println(CYAN + "\n► " + text + RESET);
    }
}
