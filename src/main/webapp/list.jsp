<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.datasplit.model.StudentFullProfile" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Nexus | Grand Master Table</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            min-height: 100vh;
            background: linear-gradient(135deg, #0f0c29 0%, #302b63 50%, #24243e 100%);
            color: white;
            font-family: 'Segoe UI', system-ui, sans-serif;
            padding: 40px 20px;
        }

        .header {
            text-align: center;
            margin-bottom: 40px;
        }

        h1 {
            color: #00d2ff;
            font-size: 2.4rem;
            text-transform: uppercase;
            letter-spacing: 3px;
            text-shadow: 0 2px 15px rgba(0, 210, 255, 0.3);
        }

        .info-bar {
            text-align: center;
            color: rgba(255,255,255,0.6);
            font-size: 0.95rem;
            margin-bottom: 25px;
        }

        .glass-container {
            background: rgba(255, 255, 255, 0.06);
            backdrop-filter: blur(16px);
            -webkit-backdrop-filter: blur(16px);
            border: 1px solid rgba(0, 210, 255, 0.3); /* Neon cyan border */
            border-radius: 20px;
            padding: 25px;
            overflow-x: auto;
            box-shadow: 0 0 30px rgba(0, 210, 255, 0.12);
        }

        table {
            width: 100%;
            min-width: 1200px;
            border-collapse: separate;
            border-spacing: 0;
        }

        th, td {
            padding: 16px 14px;
            text-align: left;
            border-bottom: 1px solid rgba(255, 255, 255, 0.08);
            font-size: 0.92rem;
        }

        th {
            color: #00d2ff;
            font-weight: 600;
            letter-spacing: 0.8px;
            background: rgba(0, 210, 255, 0.08);
            border-bottom: 2px solid #00d2ff;
        }

        tr:hover {
            background: rgba(255, 255, 255, 0.05);
            transition: background 0.2s;
        }

        .status-badge {
            background: rgba(0, 255, 136, 0.18);
            color: #00ff88;
            padding: 5px 10px;
            border-radius: 6px;
            font-size: 0.78rem;
            font-weight: 600;
            border: 1px solid rgba(0, 255, 136, 0.4);
        }

        .empty-field {
            color: rgba(255,255,255,0.25);
            font-style: italic;
        }

        .back-btn {
            display: inline-block;
            margin-top: 35px;
            padding: 12px 28px;
            background: linear-gradient(90deg, #00d2ff, #3a7bd5);
            color: white;
            text-decoration: none;
            border-radius: 10px;
            font-weight: bold;
            transition: all 0.3s ease;
        }

        .back-btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 10px 25px rgba(0, 210, 255, 0.4);
        }
    </style>
</head>
<body>

    <div class="header">
        <h1>Grand Master Table</h1>
        <div class="info-bar">
            <c:set var="studentCount" value="${studentList != null ? studentList.size() : 0}" />
            Showing ${studentCount} student${studentCount == 1 ? '' : 's'} • 
            Last updated: <%= new java.util.Date().toString() %>
        </div>
    </div>

    <div class="glass-container">
        <c:choose>
            <c:when test="${empty studentList}">
                <div style="text-align: center; padding: 60px 20px; color: rgba(255,255,255,0.5); font-size: 1.2rem;">
                    No students registered yet in the Grand Master Table.
                </div>
            </c:when>

            <c:otherwise>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Class</th>
                        <th>DOB</th>
                        <th>Father</th>
                        <th>Mother</th>
                        <th>Mother Tongue</th>
                        <th>Native Place</th>
                        <th>Income (₹)</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Aadhaar</th>
                    </tr>
                    <c:forEach var="s" items="${studentList}">
                        <tr>
                            <td>
                                <span class="status-badge">ID</span>
                                <strong>${s.studentId}</strong>
                            </td>
                            <td>${s.name}</td>
                            <td>${s.studentClass}</td>
                            <td class="${empty s.dob ? 'empty-field' : ''}">
                                ${empty s.dob ? '—' : s.dob}
                            </td>
                            <td class="${empty s.fatherName ? 'empty-field' : ''}">
                                ${empty s.fatherName ? '—' : s.fatherName}
                            </td>
                            <td class="${empty s.motherName ? 'empty-field' : ''}">
                                ${empty s.motherName ? '—' : s.motherName}
                            </td>
                            <td class="${empty s.motherTongue ? 'empty-field' : ''}">
                                ${empty s.motherTongue ? '—' : s.motherTongue}
                            </td>
                            <td class="${empty s.nativePlace ? 'empty-field' : ''}">
                                ${empty s.nativePlace ? '—' : s.nativePlace}
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${s.income > 0}">
                                        ${String.format("%,.0f", s.income)}
                                    </c:when>
                                    <c:otherwise>—</c:otherwise>
                                </c:choose>
                            </td>
                            <td class="${empty s.email ? 'empty-field' : ''}">
                                ${empty s.email ? '—' : s.email}
                            </td>
                            <td class="${empty s.phoneNumber ? 'empty-field' : ''}">
                                ${empty s.phoneNumber ? '—' : s.phoneNumber}
                            </td>
                            <td class="${empty s.aadharNumber ? 'empty-field' : ''}">
                                ${empty s.aadharNumber ? '—' : s.aadharNumber}
                            </td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

    <div style="text-align: center; margin-top: 40px;">
        <a href="index.html" class="back-btn">← Return to Nexus Input</a>
    </div>

</body>
</html>