
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.demo.model.Doctor" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Doctor Records</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #eef2f7;
    padding: 30px;
}

.container {
    background: white;
    padding: 25px;
    border-radius: 10px;
    overflow-x: auto;
}

h2 {
    color: #1e3a5f;
}

a {
    display: inline-block;
    padding: 10px 16px;
    background: #2563eb;
    color: white;
    text-decoration: none;
    border-radius: 5px;
    margin-right: 8px;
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
    background: #1e3a5f;
    color: white;
}
</style>
</head>

<body>

<div class="container">

    <h2>Doctor Records</h2>

    <a href="<%= request.getContextPath() %>/dashboard.jsp">Dashboard</a>

    <table>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Specialization</th>
            <th>Experience</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Availability</th>
        </tr>

        <%
            List<Doctor> doctors =
                (List<Doctor>) request.getAttribute("doctors");

            if (doctors != null && !doctors.isEmpty()) {
                for (Doctor doctor : doctors) {
        %>

        <tr>
            <td><%= doctor.getId() %></td>
            <td><%= doctor.getFullname() %></td>
            <td><%= doctor.getSpecialization() %></td>
            <td><%= doctor.getExperience() %></td>
            <td><%= doctor.getPhone() %></td>
            <td><%= doctor.getEmail() %></td>
            <td><%= doctor.getAvailability() %></td>
        </tr>

        <%
                }
            } else {
        %>

        <tr>
            <td colspan="7">No doctor records found.</td>
        </tr>

        <% } %>

    </table>

</div>

</body>
</html>
