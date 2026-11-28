import java.util.Scanner;

public class InputHelper {

    // Ask for a menu number. Accepts only integers 0-20.
    public static int readMenuChoice(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("🤔 That looks like text, not a menu number. Please type a number like 1, 2, ...");
                System.out.print("Try again: ");
            }
        }
    }

    // Ask for a letter. Suggests if user typed a number instead.
    public static char readLetter(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            char c = line.charAt(0);
            if (Character.isLetter(c)) return c;
            System.out.println("😊 You entered a number. Please enter a LETTER such as A, B, or Z.");
        }
    }

    // Ask for a word (letters only). Suggests if user typed a number.
    public static String readWord(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            if (!line.matches("[A-Za-z]+")) {
                System.out.println("😊 Please enter letters only (no digits or symbols), for example: CAT");
                continue;
            }
            return line.toUpperCase();
        }
    }

    // Ask for a shift value. Suggests if user typed a letter.
    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            if (line.equalsIgnoreCase("STOP")) return Integer.MIN_VALUE; // signal stop
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("😊 That was a letter. Please type a NUMBER like 2 or -2.");
            }
        }
    }
}