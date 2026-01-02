package com.studentregistration.servlet;

import com.studentregistration.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "ShowAllServlet", urlPatterns = {"/show_all"})
public class ShowAllServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        StudentDAO dao = new StudentDAO();
        try {
            req.setAttribute("students", dao.getAllStudents());
        } catch (SQLException ex) {
            req.setAttribute("error", "Unable to retrieve student list: " + ex.getMessage());
        }
        req.getRequestDispatcher("/views/showAll.jsp").forward(req, resp);
    }
}