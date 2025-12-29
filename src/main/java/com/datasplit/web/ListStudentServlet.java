package com.datasplit.web;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.datasplit.db.StudentDAO;
import com.datasplit.model.StudentFullProfile;

/**
 * Servlet that displays the list of all registered students
 * (the "Grand Master" table view)
 */
@WebServlet("/listStudents")
public class ListStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1. Get data from DAO
            StudentDAO dao = new StudentDAO();
            List<StudentFullProfile> studentList = dao.getAllStudents();

            // 2. Set as request attribute for JSP access
            request.setAttribute("studentList", studentList);

            // 3. Optional: Add useful metadata for better UX in JSP
            request.setAttribute("totalStudents", studentList.size());
            request.setAttribute("currentTime", new java.util.Date().toString());

            // 4. Forward to JSP view
            request.getRequestDispatcher("/list.jsp").forward(request, response);

        } catch (Exception e) {
            // Basic error handling - in production use logging framework
            e.printStackTrace();
            request.setAttribute("errorMessage", 
                "Failed to load student list: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}