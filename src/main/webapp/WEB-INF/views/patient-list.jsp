
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patient Records</title>

<style>
    * {
        box-sizing: border-box;
    }

    body {
        margin: 0;
        padding: 40px;
        font-family: Arial, sans-serif;
        background: #eef1f8;
    }

    .container {
        max-width: 1400px;
        margin: auto;
        padding: 35px;
        background: white;
        border-radius: 15px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.08);
    }

    h1 {
        color: #203f63;
        margin-bottom: 30px;
    }

    .btn {
        display: inline-block;
        padding: 14px 22px;
        margin-right: 8px;
        margin-bottom: 25px;
        background: #2864e8;
        color: white;
        text-decoration: none;
        border-radius: 7px;
        font-size: 17px;
    }

    .btn:hover {
        background: #174bb8;
    }

    table {
        width: 100%;
        border-collapse: collapse;
    }

    th {
        background: #203f63;
        color: white;
        padding: 18px;
        text-align: left;
    }

    td {
        padding: 16px;
        border: 1px solid #ddd;
        color: #222;
    }

    tr:hover {
        background: #f3f6fb;
    }

    .empty {
        text-align: center;
        padding: 25px;
        color: #777;
    }

    @media (max-width: 768px) {
        body {
            padding: 15px;
        }

        .container {
            padding: 15px;
            overflow-x: auto;
        }

        table {
            min-width: 750px;
        }
    }
</style>
</head>

<body>

<div class="container">

    <h1>Patient Records</h1>

    <a href="${pageContext.request.contextPath}/patients?action=new"
       class="btn">
        Add New Patient
    </a>

    <a href="${pageContext.request.contextPath}/dashboard"
       class="btn">
        Dashboard
    </a>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Date of Birth</th>
                <th>Gender</th>
                <th>Blood Group</th>
                <th>Phone</th>
                <th>Email</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="patient" items="${patients}">
                <tr>
                    <td>${patient.id}</td>
                    <td>${patient.fullname}</td>
                    <td>${patient.dob}</td>
                    <td>${patient.gender}</td>
                    <td>${patient.bloodGroup}</td>
                    <td>${patient.phone}</td>
                    <td>${patient.email}</td>
                </tr>
            </c:forEach>

            <c:if test="${empty patients}">
                <tr>
                    <td colspan="7" class="empty">
                        No patient records found.
                    </td>
                </tr>
            </c:if>
        </tbody>
    </table>

</div>

</body>
</html>
