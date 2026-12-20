/**
 * Question.java
 * Stores a single multiple-choice quiz question, its four options (A-D),
 * and the correct answer letter.
 */
public class Question {
    private int id;
    private String questionText;
    private String[] options;
    private String correctAnswer;

    // Constructor to initialize a Question object
    public Question(int id, String questionText, String[] options, String correctAnswer) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer.toUpperCase();
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    // Checks whether the user's selected letter matches the correct answer
    public boolean isCorrect(String userAnswer) {
        if (userAnswer == null) {
            return false;
        }
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }

    // Converts option letter (A, B, C, D) to option text
    public String getOptionText(String letter) {
        if (letter == null) {
            return "Not Answered";
        }
        switch (letter.trim().toUpperCase()) {
            case "A":
                return options[0];
            case "B":
                return options[1];
            case "C":
                return options[2];
            case "D":
                return options[3];
            default:
                return "Not Answered";
        }
    }

    public String getCorrectOptionText() {
        return getOptionText(correctAnswer);
    }
}
