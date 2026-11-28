public class CodingDecoder {

    public static String codeOppositeWord(String word) {
        StringBuilder sb = new StringBuilder();
        for (char ch : word.toCharArray()) {
            sb.append(AlphabetUtils.isLetter(ch) ? AlphabetUtils.oppositeLetter(ch) : ch);
        }
        return sb.toString();
    }

    public static int positionSum(String word) {
        int sum = 0;
        for (char ch : word.toCharArray()) {
            if (AlphabetUtils.isLetter(ch)) sum += AlphabetUtils.forwardPosition(ch);
        }
        return sum;
    }

    public static String shiftWord(String word, int shift) {
        StringBuilder sb = new StringBuilder();
        shift = ((shift % 26) + 26) % 26;
        for (char ch : word.toCharArray()) {
            if (AlphabetUtils.isLetter(ch)) {
                char upper = Character.toUpperCase(ch);
                sb.append((char) ('A' + (upper - 'A' + shift) % 26));
            } else sb.append(ch);
        }
        return sb.toString();
    }

    public static String reverseWord(String word) {
        return new StringBuilder(word).reverse().toString();
    }

    // SSC Style: Letter -> Number coding (A=1 ... Z=26 written as string)
    public static String letterToNumberCoding(String word) {
        StringBuilder sb = new StringBuilder();
        for (char ch : word.toCharArray()) {
            if (AlphabetUtils.isLetter(ch))
                sb.append(AlphabetUtils.forwardPosition(ch)).append(" ");
        }
        return sb.toString().trim();
    }

    // SSC Style: Reverse letters, then shift forward by n
    public static String reverseAndShift(String word, int shift) {
        return shiftWord(reverseWord(word), shift);
    }

    // SSC Style: Alternate letters — odd positions forward, even opposite
    public static String alternateCoding(String word) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (char ch : word.toCharArray()) {
            if (AlphabetUtils.isLetter(ch)) {
                sb.append(i % 2 == 1 ? AlphabetUtils.oppositeLetter(ch) : ch);
            } else sb.append(ch);
            i++;
        }
        return sb.toString();
    }

    // SSC Style: Sum of alternate positions (odd index vs even index)
    public static String alternateSum(String word) {
        int odd = 0, even = 0, i = 1;
        for (char ch : word.toCharArray()) {
            if (AlphabetUtils.isLetter(ch)) {
                if (i % 2 == 1) odd += AlphabetUtils.forwardPosition(ch);
                else even += AlphabetUtils.forwardPosition(ch);
            }
            i++;
        }
        return "Odd positions sum = " + odd + ", Even positions sum = " + even;
    }
}