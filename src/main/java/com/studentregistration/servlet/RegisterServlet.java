package com.studentregistration.servlet;

import com.studentregistration.dao.StudentDAO;
import com.studentregistration.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {
    private static final Pattern EMAIL_REGEX = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String name = sanitize(req.getParameter("name"));
        String email = sanitize(req.getParameter("email"));
        String yearStr = sanitize(req.getParameter("year"));

        Map<String, String> errors = new HashMap<>();

        // Validation
        if (name == null || name.isEmpty()) {
            errors.put("name", "Name is required.");
        } else if (name.length() < 2 || name.length() > 100) {
            errors.put("name", "Name must be between 2 and 100 characters.");
        }

        if (email == null || email.isEmpty()) {
            errors.put("email", "Email is required.");
        } else if (email.length() > 100 || !EMAIL_REGEX.matcher(email).matches()) {
            errors.put("email", "Enter a valid email up to 100 characters.");
        }

        int year = -1;
        try {
            year = Integer.parseInt(yearStr);
            if (year < 1 || year > 4) {
                errors.put("year", "Year must be between 1 and 4.");
            }
        } catch (NumberFormatException e) {
            errors.put("year", "Year is required and must be a number between 1 and 4.");
        }

        StudentDAO dao = new StudentDAO();
        try {
            if (errors.isEmpty()) {
                // Duplicate email check
                if (dao.isEmailExists(email)) {
                    errors.put("email", "Email already registered.");
                } else {
                    Student s = new Student(name, email, year);
                    boolean ok = dao.addStudent(s);
                    if (ok) {
                        req.setAttribute("message", "Registration successful!");
                        req.setAttribute("studentName", s.getName());
                        // Forward to success page
                        req.getRequestDispatcher("/views/success.jsp").forward(req, resp);
                        return;
                    } else {
                        errors.put("general", "Unable to register at this time. Please try again later.");
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            errors.put("general", "An unexpected error occurred: " + ex.getMessage());
        }

        // Preserve form data
        req.setAttribute("errors", errors);
        req.setAttribute("name", name);
        req.setAttribute("email", email);
        req.setAttribute("year", yearStr);

        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    private String sanitize(String value) {
        if (value == null) return null;
        return value.trim();
    }
}