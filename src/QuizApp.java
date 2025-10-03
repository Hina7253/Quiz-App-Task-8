import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class QuizApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final String LEADERBOARD_FILE = "leaderboard.txt";
    private static final int PASS_PERCENTAGE = 50;

    public static void main(String[] args) {
        System.out.println("Welcome to the Enhanced Quiz App!");

        boolean playAgain = true;
        while (playAgain) {
            System.out.print("\nEnter your name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) name = "Anonymous";

            List<Question> questions = loadQuestions();
            Collections.shuffle(questions); // random order

            int score = conductQuiz(questions);
            int total = questions.size();
            double percentage = (score * 100.0) / total;
            boolean passed = percentage >= PASS_PERCENTAGE;

            System.out.println("\nQuiz Over!");
            System.out.println(name + ", Your Score: " + score + "/" + total + " (" + String.format("%.1f", percentage) + "%)");
            System.out.println("Result: " + (passed ? "Passed 🎉" : "Failed ❌"));

            try {
                saveToLeaderboard(name, score, total, percentage);
                System.out.println("Saved your score to leaderboard.");
            } catch (IOException e) {
                System.out.println("Could not save leaderboard: " + e.getMessage());
            }

            playAgain = askPlayAgain();
        }

        System.out.println("Thank you for playing! Goodbye.");
        sc.close();
    }

    private static List<Question> loadQuestions() {
        List<Question> list = new ArrayList<>();

        list.add(new Question("Which language is platform independent?",
                new String[]{"C", "C++", "Java", "Python"}, 3));

        list.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"super", "this", "extends", "implements"}, 3));

        list.add(new Question("Which company originally developed Java?",
                new String[]{"Microsoft", "Sun Microsystems", "Google", "Oracle"}, 2));

        list.add(new Question("What is the size of int in Java (in bits)?",
                new String[]{"8", "16", "32", "64"}, 3));

        list.add(new Question("Which collection allows duplicate elements?",
                new String[]{"Set", "Map", "List", "Tree"}, 3));

        return list;
    }

    private static int conductQuiz(List<Question> questions) {
        int score = 0;
        int qNo = 1;

        for (Question q : questions) {
            q.displayQuestion(qNo);
            int answer = readAnswer(q.getOptionCount());
            if (q.isCorrect(answer)) {
                System.out.println("Correct ✅");
                score++;
            } else {
                System.out.println("Wrong ❌ (Correct answer: " + q.getCorrectAnswerText() + ")");
            }
            qNo++;
        }
        return score;
    }

    private static int readAnswer(int optionCount) {
        while (true) {
            System.out.print("Your answer (1-" + optionCount + "): ");
            String line = sc.nextLine().trim();
            try {
                int ans = Integer.parseInt(line);
                if (ans >= 1 && ans <= optionCount) return ans;
                else System.out.println("Please enter a number between 1 and " + optionCount + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void saveToLeaderboard(String name, int score, int total, double percentage) throws IOException {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String now = LocalDateTime.now().format(dtf);
        String line = String.format("%s | %d/%d | %.1f%% | %s%n", name, score, total, percentage, now);

        try (FileWriter fw = new FileWriter(LEADERBOARD_FILE, true)) {
            fw.write(line);
        }
    }

    private static boolean askPlayAgain() {
        while (true) {
            System.out.print("\nDo you want to play again? (y/n): ");
            String ans = sc.nextLine().trim().toLowerCase();
            if (ans.equals("y") || ans.equals("yes")) return true;
            if (ans.equals("n") || ans.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }
}
