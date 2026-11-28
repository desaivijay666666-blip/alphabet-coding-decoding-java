import java.util.Scanner;

public class Main {

    static void showEjoty() {
        System.out.println("\n📚 EJOTY TRICK (multiples of 5):");
        for (char c : new char[]{'E','J','O','T','Y'})
            System.out.println("  " + c + " = " + AlphabetUtils.forwardPosition(c));
        System.out.println("💡 Use EJOTY to quickly find nearby letters.");
    }

    static void showChart() {
        System.out.println("\n📊 A-Z CHART (Forward / Reverse):");
        for (char c = 'A'; c <= 'Z'; c++)
            System.out.printf("%c: %2d / %2d%n",
                    c, AlphabetUtils.forwardPosition(c), AlphabetUtils.reversePosition(c));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= 🔤 ALPHABET CODING-DECODING TOOLKIT 🔤 =========");
            System.out.println("1.  EJOTY Memory Trick");
            System.out.println("2.  Alphabet Position Chart");
            System.out.println("3.  Forward Alphabet Position");
            System.out.println("4.  Reverse Alphabet Position");
            System.out.println("5.  Opposite Letter Finder");
            System.out.println("6.  Word Coding - Opposite Letters");
            System.out.println("7.  Word Position Sum");
            System.out.println("8.  Forward / Backward Shifting");
            System.out.println("9.  Reverse a Word");
            System.out.println("10. Letter → Number Coding (SSC)");
            System.out.println("11. Alternate Letter Coding (SSC)");
            System.out.println("12. Alternate Position Sum (SSC)");
            System.out.println("13. Mirror Coding (SSC)");
            System.out.println("14. 🎯 Practice Quiz (500 SSC PYQs)");
            System.out.println("0.  Exit");
            System.out.print("Enter your choice: ");

            choice = InputHelper.readMenuChoice(sc);

            switch (choice) {
                case 1 -> showEjoty();
                case 2 -> showChart();
                case 3 -> {
                    char c = InputHelper.readLetter(sc, "Enter a letter: ");
                    System.out.println(c + " = " + AlphabetUtils.forwardPosition(c));
                }
                case 4 -> {
                    char c = InputHelper.readLetter(sc, "Enter a letter: ");
                    System.out.println(c + " reverse = " + AlphabetUtils.reversePosition(c));
                }
                case 5 -> {
                    char c = InputHelper.readLetter(sc, "Enter a letter: ");
                    System.out.println(c + " opposite = " + AlphabetUtils.oppositeLetter(c));
                }
                case 6 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println(w + " -> " + CodingDecoder.codeOppositeWord(w));
                }
                case 7 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println("Sum of " + w + " = " + CodingDecoder.positionSum(w));
                }
                case 8 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    int s = InputHelper.readInt(sc, "Enter shift (e.g. 2 or -2): ");
                    if (s == Integer.MIN_VALUE) { System.out.println("Cancelled."); break; }
                    System.out.println("Shifted: " + CodingDecoder.shiftWord(w, s));
                }
                case 9 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println("Reverse: " + CodingDecoder.reverseWord(w));
                }
                case 10 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println("Number coding: " + CodingDecoder.letterToNumberCoding(w));
                }
                case 11 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println("Alternate coding: " + CodingDecoder.alternateCoding(w));
                }
                case 12 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println(CodingDecoder.alternateSum(w));
                }
                case 13 -> {
                    String w = InputHelper.readWord(sc, "Enter a word: ");
                    System.out.println("Mirror code: " + CodingDecoder.codeOppositeWord(w));
                }
                case 14 -> Quiz.runQuiz(sc);
                case 0 -> System.out.println("👋 Goodbye! Keep practising!");
                default -> System.out.println("⚠️  Please choose a number between 0 and 14.");
            }
        } while (choice != 0);

        sc.close();
    }
}