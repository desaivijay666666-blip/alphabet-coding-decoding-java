import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuestionBank {

    public static class Question {
        public String text;
        public String correct;   // always stored as String for flexible compare
        public String type;      // "INT" or "CHAR" — used for type checking

        public Question(String text, String correct, String type) {
            this.text = text; this.correct = correct; this.type = type;
        }
    }

    // Build 500 unique-ish questions spread across SSC categories
    public static List<Question> build() {
        List<Question> list = new ArrayList<>();
        Random r = new Random(20260101);   // fixed seed = reproducible

        // Category 1: Forward position  (100 questions)
        for (int i = 0; i < 100; i++) {
            char c = (char) ('A' + r.nextInt(26));
            list.add(new Question("Position of " + c + " in the alphabet?",
                    String.valueOf(AlphabetUtils.forwardPosition(c)), "INT"));
        }

        // Category 2: Reverse position  (80)
        for (int i = 0; i < 80; i++) {
            char c = (char) ('A' + r.nextInt(26));
            list.add(new Question("Reverse position of " + c + "?",
                    String.valueOf(AlphabetUtils.reversePosition(c)), "INT"));
        }

        // Category 3: Opposite letter  (80)
        for (int i = 0; i < 80; i++) {
            char c = (char) ('A' + r.nextInt(26));
            list.add(new Question("Opposite letter of " + c + "?",
                    String.valueOf(AlphabetUtils.oppositeLetter(c)), "CHAR"));
        }

        // Category 4: Position sum of word  (80)
        String[] words = {"CAT","DOG","BAT","SUN","MAN","BAG","TOP","RED","GUN","BOX",
                "FLY","KEY","CAR","RAT","CUP","JAR","LOG","MAP","NET","OWL"};
        for (int i = 0; i < 80; i++) {
            String w = words[r.nextInt(words.length)];
            list.add(new Question("Sum of positions of " + w + "?",
                    String.valueOf(CodingDecoder.positionSum(w)), "INT"));
        }

        // Category 5: Forward shift coding  (80)
        for (int i = 0; i < 80; i++) {
            String w = words[r.nextInt(words.length)];
            int s = 1 + r.nextInt(3);           // shift 1..3
            list.add(new Question(w + " shifted forward by " + s + "?",
                    CodingDecoder.shiftWord(w, s), "CHAR"));
        }

        // Category 6: Opposite letter word coding (SSC style)  (80)
        for (int i = 0; i < 80; i++) {
            String w = words[r.nextInt(words.length)];
            list.add(new Question("Opposite-letter code of " + w + "?",
                    CodingDecoder.codeOppositeWord(w), "CHAR"));
        }

        return list;
    }
}