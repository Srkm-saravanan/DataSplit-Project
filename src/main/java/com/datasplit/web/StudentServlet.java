package com.datasplit.web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.datasplit.db.StudentDAO;
import com.datasplit.model.StudentFullProfile;

@WebServlet("/saveStudent")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Important for proper handling of names with special characters
        request.setCharacterEncoding("UTF-8");

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        try {
            // 1. Read and clean form parameters
            String studentId     = getTrimmedOrNull(request, "studentId");
            String name          = getTrimmedOrNull(request, "name");
            String studentClass  = getTrimmedOrNull(request, "studentClass");
            String dob           = getTrimmedOrNull(request, "dob");
            String fatherName    = getTrimmedOrNull(request, "fatherName");
            String motherName    = getTrimmedOrNull(request, "motherName");
            String motherTongue  = getTrimmedOrNull(request, "motherTongue");
            String nativePlace   = getTrimmedOrNull(request, "nativePlace");
            String incomeStr     = request.getParameter("income");
            String email         = getTrimmedOrNull(request, "email");
            String phoneNumber   = getTrimmedOrNull(request, "phoneNumber");
            String aadharNumber  = getTrimmedOrNull(request, "aadharNumber");

            // 2. Validate required fields
            if (isEmpty(studentId) || isEmpty(name) || isEmpty(studentClass)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
                                  "Student ID, Name and Class are mandatory!");
                return;
            }

            // 3. Build student object
            StudentFullProfile student = new StudentFullProfile();
            student.setStudentId(studentId);
            student.setName(name);
            student.setStudentClass(studentClass);
            student.setDob(dob);

            student.setFatherName(fatherName);
            student.setMotherName(motherName);
            student.setMotherTongue(motherTongue);
            student.setNativePlace(nativePlace);

            // Safe income parsing (default 0 if missing/invalid)
            double income = 0.0;
            if (incomeStr != null && !incomeStr.trim().isEmpty()) {
                try {
                    income = Double.parseDouble(incomeStr.trim());
                } catch (NumberFormatException e) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
                                      "Invalid family income format!");
                    return;
                }
            }
            student.setIncome(income);

            student.setEmail(email);
            student.setPhoneNumber(phoneNumber);
            student.setAadharNumber(aadharNumber);

            // 4. Save to database
            StudentDAO dao = new StudentDAO();
            boolean success = dao.saveStudent(student);

            // 5. Mission Accomplished! → Tell AJAX client the result
            if (success) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("Success");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
                                  "Failed to save student data");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
                              "Server error: " + e.getMessage());
        }
    }

    /**
     * Get trimmed parameter or null if empty/missing
     */
    private String getTrimmedOrNull(HttpServletRequest request, String paramName) {
        String value = request.getParameter(paramName);
        if (value == null) return null;
        value = value.trim();
        return value.isEmpty() ? null : value;
    }

    /**
     * Check if string is null or empty after trim
     */
    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}