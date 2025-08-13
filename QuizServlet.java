package com.example.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/QuizServlet")
public class QuizServlet extends HttpServlet {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/quizdb";
    private static final String DB_USER = "root"; // Change as needed
    private static final String DB_PASS = "cslikitha"; // Change as needed

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Show quiz from DB
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM questions");

            out.println("<html><body>");
            out.println("<h2>Java Quiz</h2>");
            out.println("<form action='quiz' method='post'>");

            while (rs.next()) {
                int id = rs.getInt("id");
                out.println("<p>" + rs.getString("question") + "</p>");
                out.println("<input type='radio' name='q" + id + "' value='" + rs.getString("option1") + "'>" + rs.getString("option1") + "<br>");
                out.println("<input type='radio' name='q" + id + "' value='" + rs.getString("option2") + "'>" + rs.getString("option2") + "<br>");
                out.println("<input type='radio' name='q" + id + "' value='" + rs.getString("option3") + "'>" + rs.getString("option3") + "<br><br>");
            }

            out.println("<input type='submit' value='Submit Quiz'>");
            out.println("</form>");
            out.println("</body></html>");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Process answers
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int score = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM questions");

            while (rs.next()) {
                int id = rs.getInt("id");
                String correct = rs.getString("correct_answer");
                String answer = request.getParameter("q" + id);
                if (correct.equals(answer)) {
                    score++;
                }
            }

            out.println("<html><body>");
            out.println("<h2>Quiz Results</h2>");
            out.println("<p>Your Score: " + score + "</p>");
            out.println("<a href='quiz.html'>Take Quiz Again</a>");
            out.println("</body></html>");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
