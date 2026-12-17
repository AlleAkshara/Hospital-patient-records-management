
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Medical Records Management</title>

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

h2, h3 {
    color: #333;
}

label {
    display: block;
    margin-top: 12px;
}

input, textarea, button {
    width: 100%;
    padding: 10px;
    margin-top: 6px;
    box-sizing: border-box;
}

textarea {
    height: 80px;
}

button {
    background: #007bff;
    color: white;
    border: none;
    cursor: pointer;
    margin-top: 15px;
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
}

.success {
    color: green;
}
</style>
</head>

<body>

<div class="container">

    <h2>Medical Records Management</h2>

    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <c:if test="${not empty successMessage}">
        <p class="success">${successMessage}</p>
    </c:if>

    <h3>Add Medical Record</h3>

    <form action="${pageContext.request.contextPath}/medical-records"
          method="post">

        <label>Patient ID</label>
        <input type="number" name="patientId" min="1" required>

        <label>Doctor ID</label>
        <input type="number" name="doctorId" min="1" required>

        <label>Diagnosis</label>
        <input type="text" name="diagnosis" required>

        <label>Treatment</label>
        <textarea name="treatment" required></textarea>

        <label>Prescribed Medicines</label>
        <textarea name="medicines"></textarea>

        <label>Record Date</label>
        <input type="date" name="recordDate" required>

        <button type="submit">Save Medical Record</button>

    </form>

    <hr>

    <h3>Medical Records List</h3>

    <table>
        <thead>
            <tr>
                <th>Record ID</th>
                <th>Patient ID</th>
                <th>Doctor ID</th>
                <th>Diagnosis</th>
                <th>Treatment</th>
                <th>Medicines</th>
                <th>Record Date</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="record" items="${medicalRecords}">
                <tr>
                    <td>${record.id}</td>
                    <td>${record.patientId}</td>
                    <td>${record.doctorId}</td>
                    <td>${record.diagnosis}</td>
                    <td>${record.treatment}</td>
                    <td>${record.medicines}</td>
                    <td>${record.recordDate}</td>
                </tr>
            </c:forEach>

            <c:if test="${empty medicalRecords}">
                <tr>
                    <td colspan="7">No medical records found.</td>
                </tr>
            </c:if>
        </tbody>
    </table>

</div>

</body>
</html>
