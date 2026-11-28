public class AlphabetUtils {

    public static int forwardPosition(char c) {
        c = Character.toUpperCase(c);
        return c - 'A' + 1;
    }

    public static int reversePosition(char c) {
        return 27 - forwardPosition(c);
    }

    public static char oppositeLetter(char c) {
        c = Character.toUpperCase(c);
        return (char) ('Z' - (c - 'A'));
    }

    public static boolean isLetter(char c) {
        return Character.isLetter(c);
    }

    // Mirror coding (same as opposite) — SSC term
    public static char mirrorLetter(char c) {
        return oppositeLetter(c);
    }
}