<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.datasplit.model.StudentFullProfile" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Profile: Project DataSplit</title>
    <style>
        table { border-collapse: collapse; width: 50%; margin: 20px 0; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f2f2f2; color: #333; }
    </style>
</head>
<body>
    <h2>Student Profile (Data Merged from Split Tables)</h2>
    <%
        StudentFullProfile student = (StudentFullProfile) request.getAttribute("studentData");
        if (student != null) {
    %>
    <table>
        <tr><th>Field</th><th>Value</th></tr>
        <tr><td>ID</td><td><%= student.getStudentId() %></td></tr>
        <tr><td>Name</td><td><%= student.getName() %></td></tr>
        <tr><td>Class</td><td><%= student.getStudentClass() %></td></tr>
        <tr><td>Age</td><td><%= student.getAge() %></td></tr>
        <tr><td>Email</td><td><%= student.getEmail() %></td></tr>
        <tr><td>Father's Name</td><td><%= student.getFatherName() %></td></tr>
    </table>
    <% } else { %>
        <p style="color:red;">Student not found!</p>
    <% } %>
    <br>
    <a href="index.html">Back to Registration</a>
</body>
</html>