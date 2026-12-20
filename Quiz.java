/**
 * Quiz.java
 * Holds all six Java quiz questions in a Java array, calculates scores on
 * the backend, and formats both questions and results as JSON strings.
 * No database or external JSON library is required.
 */
public class Quiz {
    private final Question[] questions;

    // Constructor populates the quiz with the 6 required Java questions
    public Quiz() {
        this.questions = new Question[] {
            new Question(
                1,
                "What type of programming language is Java?",
                new String[] { "OOP", "POP", "Frontend", "NOTA" },
                "A"
            ),
            new Question(
                2,
                "Which keyword is used to create a class in Java?",
                new String[] { "Class", "CLASS", "class", "CLassDemo" },
                "C"
            ),
            new Question(
                3,
                "Which function gets executed first in a Java program?",
                new String[] { "start()", "run()", "main()", "begin()" },
                "C"
            ),
            new Question(
                4,
                "Which data type stores integer numbers?",
                new String[] { "int", "String", "boolean", "char" },
                "A"
            ),
            new Question(
                5,
                "Which symbol terminates a statement in Java?",
                new String[] { ":", ";", "?", "." },
                "B"
            ),
            new Question(
                6,
                "while() is a _____ tested loop.",
                new String[] { "Pre", "Post", "Both", "None" },
                "A",
            new Question(
                7,
                "Which of the following is NOT a primitive data type in Java?",
                new String[] { "int","char", "boolean", "String", "char" },
                "C"
            ),
            new Question(
                8,
                "What happens if you try to access an array index that does not exist?",
                new String[] { "It returns null","It returns 0", "It throws an ArrayIndexOutOfBoundsException", "It causes a compile-time error"},
                "C"
            ),
            
            new Question(
                9,
                "What is the size of an int data type in Java?",
                new String[] { "16 bits","32 bits", "64 bits", "depends on os"},
                "B"
            ),
                
            new Question(
                10,
                "How do you correctly compare the content of two String objects in Java?",
                new String[] { "str1 == str2","str1.equals(str2)", "• str1 = str2", "str1.compare(str2)"},
                "B")
        };
    }

    public Question[] getQuestions() {
        return questions;
    }

    public int getTotalQuestions() {
        return questions.length;
    }

    /**
     * Builds a JSON array of questions WITHOUT exposing correct answers.
     * Sent to the frontend when the quiz starts.
     */
    public String getQuestionsAsJson() {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"totalQuestions\": ").append(questions.length).append(",\n");
        json.append("  \"questions\": [\n");

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            String[] opts = q.getOptions();

            json.append("    {\n");
            json.append("      \"id\": ").append(q.getId()).append(",\n");
            json.append("      \"question\": \"").append(escapeJson(q.getQuestionText())).append("\",\n");
            json.append("      \"options\": [\n");
            json.append("        { \"label\": \"A\", \"text\": \"").append(escapeJson(opts[0])).append("\" },\n");
            json.append("        { \"label\": \"B\", \"text\": \"").append(escapeJson(opts[1])).append("\" },\n");
            json.append("        { \"label\": \"C\", \"text\": \"").append(escapeJson(opts[2])).append("\" },\n");
            json.append("        { \"label\": \"D\", \"text\": \"").append(escapeJson(opts[3])).append("\" }\n");
            json.append("      ]\n");
            json.append("    }");

            if (i < questions.length - 1) {
                json.append(",");
            }
            json.append("\n");
        }

        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }

    /**
     * Evaluates submitted user answers on the Java backend and returns
     * the score summary and answer key as a JSON string.
     */
    public String evaluateAnswersAsJson(String[] userAnswers) {
        int totalQuestions = questions.length;
        int correctCount = 0;

        StringBuilder reviewJson = new StringBuilder();
        reviewJson.append("[\n");

        for (int i = 0; i < totalQuestions; i++) {
            Question q = questions[i];
            String selected = "";
            if (userAnswers != null && i < userAnswers.length && userAnswers[i] != null) {
                selected = userAnswers[i].trim().toUpperCase();
            }

            boolean isCorrect = q.isCorrect(selected);
            if (isCorrect) {
                correctCount++;
            }

            reviewJson.append("    {\n");
            reviewJson.append("      \"id\": ").append(q.getId()).append(",\n");
            reviewJson.append("      \"question\": \"").append(escapeJson(q.getQuestionText())).append("\",\n");
            reviewJson.append("      \"userAnswer\": \"").append(escapeJson(selected)).append("\",\n");
            reviewJson.append("      \"userAnswerText\": \"").append(escapeJson(q.getOptionText(selected))).append("\",\n");
            reviewJson.append("      \"correctAnswer\": \"").append(escapeJson(q.getCorrectAnswer())).append("\",\n");
            reviewJson.append("      \"correctAnswerText\": \"").append(escapeJson(q.getCorrectOptionText())).append("\",\n");
            reviewJson.append("      \"isCorrect\": ").append(isCorrect).append("\n");
            reviewJson.append("    }");

            if (i < totalQuestions - 1) {
                reviewJson.append(",");
            }
            reviewJson.append("\n");
        }

        reviewJson.append("  ]");

        int wrongCount = totalQuestions - correctCount;
        double percentage = (totalQuestions > 0)
            ? Math.round(((double) correctCount / totalQuestions) * 10000.0) / 100.0
            : 0.0;

        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"totalQuestions\": ").append(totalQuestions).append(",\n");
        json.append("  \"correctAnswers\": ").append(correctCount).append(",\n");
        json.append("  \"wrongAnswers\": ").append(wrongCount).append(",\n");
        json.append("  \"percentage\": ").append(percentage).append(",\n");
        json.append("  \"results\": ").append(reviewJson.toString()).append("\n");
        json.append("}");
        return json.toString();
    }

    // Escapes special characters so strings are always valid JSON
    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\t", "\\t");
    }
}
