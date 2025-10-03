public class Question {
    private String questionText;
    private String[] options;
    private int correctAnswer; // 1-based index

    public Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public boolean isCorrect(int userAnswer) {
        return userAnswer == correctAnswer;
    }

    public void displayQuestion(int number) {
        System.out.println("\nQuestion " + number + ":");
        System.out.println(questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public String getCorrectAnswerText() {
        return options[correctAnswer - 1];
    }

    public int getOptionCount() {
        return options.length;
    }
}
