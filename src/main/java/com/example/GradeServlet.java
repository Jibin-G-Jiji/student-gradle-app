package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/grade")
public class GradeServlet extends HttpServlet {

    private final GradeCalculator calculator = new GradeCalculator();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String message;
        try {
            int marks = Integer.parseInt(request.getParameter("marks"));
            message = "Marks: " + marks + ", Grade: " + calculator.gradeFor(marks);
        } catch (IllegalArgumentException e) {
            // Also covers text that is not a number, and a missing value
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            message = "Please enter a whole number between 0 and 100.";
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Grade Result</title></head>");
        out.println("<body>");
        out.println("<h1>Grade Result</h1>");
        out.println("<p>" + message + "</p>");
        out.println("<a href=\"index.html\">Try again</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
