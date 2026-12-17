
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Appointment Management</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f4f6f9;
    margin: 0;
    padding: 20px;
}

.container {
    max-width: 1100px;
    margin: auto;
    background: white;
    padding: 25px;
    border-radius: 8px;
}

h2 {
    color: #333;
}

form {
    margin-bottom: 30px;
}

input, button {
    padding: 10px;
    margin: 8px 0;
    width: 100%;
    box-sizing: border-box;
}

button {
    background: #007bff;
    color: white;
    border: none;
    cursor: pointer;
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
}

th, td {
    padding: 12px;
    border: 1px solid #ddd;
    text-align: left;
}

th {
    background: #007bff;
    color: white;
}

.error {
    color: red;
    margin-bottom: 15px;
}
</style>
</head>

<body>

<div class="container">

    <h2>Book Appointment</h2>

    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/appointments"
          method="post">

        <label>Patient ID</label>
        <input type="number" name="patientId" required>

        <label>Doctor ID</label>
        <input type="number" name="doctorId" required>

        <label>Appointment Date</label>
        <input type="date" name="appointmentDate" required>

        <label>Appointment Time</label>
        <input type="time" name="appointmentTime" required>

        <label>Reason</label>
        <input type="text" name="reason" required>

        <button type="submit">Book Appointment</button>

    </form>

    <hr>

    <h2>Appointment List</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Patient ID</th>
                <th>Doctor ID</th>
                <th>Date</th>
                <th>Time</th>
                <th>Status</th>
                <th>Reason</th>
            </tr>
        </thead>

        <tbody>

            <c:forEach var="appointment" items="${appointments}">
                <tr>
                    <td>${appointment.id}</td>
                    <td>${appointment.patientId}</td>
                    <td>${appointment.doctorId}</td>
                    <td>${appointment.appointmentDate}</td>
                    <td>${appointment.appointmentTime}</td>
                    <td>${appointment.status}</td>
                    <td>${appointment.reason}</td>
                </tr>
            </c:forEach>

            <c:if test="${empty appointments}">
                <tr>
                    <td colspan="7">No appointments found.</td>
                </tr>
            </c:if>

        </tbody>
    </table>

</div>

</body>
</html>
