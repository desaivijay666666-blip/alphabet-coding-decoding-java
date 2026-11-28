import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Quiz {

    public static void runQuiz(Scanner sc) {
        List<QuestionBank.Question> pool = QuestionBank.build();
        Collections.shuffle(pool, new Random());

        int total = 10;
        int score = 0;
        int streak = 0;

        System.out.println("\n🎯 PRACTICE QUIZ — 10 questions");
        System.out.println("💡 Type STOP at any time to exit the quiz.\n");

        for (int i = 0; i < total; i++) {
            QuestionBank.Question q = pool.get(i);
            System.out.println("Q" + (i + 1) + ": " + q.text);

            String userAns = readAnswerWithTypeCheck(sc, q.type);
            if (userAns == null) {
                System.out.println("⏹️  Quiz stopped by user. Final score: " + score + "/" + (i));
                return;
            }

            if (userAns.equalsIgnoreCase(q.correct)) {
                score++;
                streak++;
                System.out.println(pickCorrectMsg(streak));
            } else {
                streak = 0;
                System.out.println("❌ Oops! Correct answer: " + q.correct);
            }
            System.out.println();
        }

        System.out.println("🏁 Quiz finished! Score: " + score + "/" + total);
        if (score == total)      System.out.println("🌟 Perfect! You're an SSC topper!");
        else if (score >= 7)     System.out.println("👏 Great job!");
        else if (score >= 4)     System.out.println("🙂 Good effort, keep practising.");
        else                     System.out.println("💪 Don't worry — practice makes perfect!");
    }

    // Reads answer with type checking, returns null if STOP
    private static String readAnswerWithTypeCheck(Scanner sc, String expectedType) {
        while (true) {
            System.out.print("Your answer: ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            if (line.equalsIgnoreCase("STOP")) return null;

            if (expectedType.equals("INT")) {
                try {
                    Integer.parseInt(line);
                    return line;
                } catch (NumberFormatException e) {
                    System.out.println("😊 This question expects a NUMBER. Try again (or type STOP).");
                }
            } else { // CHAR expected
                if (line.matches("[A-Za-z]+")) return line.toUpperCase();
                System.out.println("😊 This question expects LETTERS. Try again (or type STOP).");
            }
        }
    }

    private static String pickCorrectMsg(int streak) {
        String[] msgs = {"✅ Correct!", "🎉 Yes!", "💯 Right!", "👍 Perfect!", "🔥 On a roll!"};
        if (streak >= 3) return "🔥 " + streak + " in a row! Keep going!";
        return msgs[new Random().nextInt(msgs.length)];
    }
}