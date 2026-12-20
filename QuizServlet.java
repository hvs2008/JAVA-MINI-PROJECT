import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * NOTE FOR APACHE TOMCAT 9 USERS:
 * If you are running Apache Tomcat 9 (Java EE 8) instead of Tomcat 10 or 11
 * (Jakarta EE), replace the four "jakarta.servlet.*" imports above with:
 *
 *   import javax.servlet.ServletException;
 *   import javax.servlet.http.HttpServlet;
 *   import javax.servlet.http.HttpServletRequest;
 *   import javax.servlet.http.HttpServletResponse;
 */

/**
 * QuizServlet.java
 * Main Java Servlet handling HTTP requests between the HTML/JS frontend and
 * the Java Quiz backend.
 *
 * Endpoints (mapped to /quiz in WEB-INF/web.xml):
 *   GET  /quiz?action=questions  -> Returns all 6 questions as JSON
 *   POST /quiz                   -> Evaluates submitted answers and returns score JSON
 */
public class QuizServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Quiz quiz;

    @Override
    public void init() throws ServletException {
        // Initialize the quiz questions once when the servlet starts
        quiz = new Quiz();
    }

    /**
     * Handles HTTP GET requests.
     * Sends the quiz questions (without correct answers) in JSON format.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-store");

        PrintWriter out = response.getWriter();
        String action = request.getParameter("action");

        if (action == null || action.equalsIgnoreCase("questions")) {
            out.print(quiz.getQuestionsAsJson());
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Unsupported action parameter. Use action=questions.\"}");
        }

        out.flush();
    }

    /**
     * Handles HTTP POST requests.
     * Reads the user's selected answers (q1 through q6), calculates the score
     * in Java using Quiz.evaluateAnswersAsJson(), and returns JSON results.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-store");

        int total = quiz.getTotalQuestions();
        String[] userAnswers = new String[total];

        // Read submitted parameters q1, q2, q3, q4, q5, q6
        for (int i = 0; i < total; i++) {
            String answer = request.getParameter("q" + (i + 1));
            userAnswers[i] = (answer != null) ? answer.trim().toUpperCase() : "";
        }

        // Calculate score and build JSON response strictly on the Java backend
        String resultJson = quiz.evaluateAnswersAsJson(userAnswers);

        PrintWriter out = response.getWriter();
        out.print(resultJson);
        out.flush();
    }
}
