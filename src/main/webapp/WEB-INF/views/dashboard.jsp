
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hospital Dashboard</title>

<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #eef2f7;
}

header {
    background: #1e3a5f;
    color: white;
    padding: 20px 35px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

header a {
    color: white;
    text-decoration: none;
    background: #dc3545;
    padding: 10px 16px;
    border-radius: 5px;
}

.container {
    padding: 35px;
}

.cards {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
    gap: 20px;
    margin-top: 30px;
}

.card {
    background: white;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 3px 12px rgba(0,0,0,0.08);
    text-align: center;
}

.card h3 {
    color: #1e3a5f;
}

.card a {
    display: inline-block;
    background: #2563eb;
    color: white;
    padding: 10px 18px;
    text-decoration: none;
    border-radius: 5px;
}
</style>
</head>

<body>

<header>
    <h2>Hospital Management System</h2>
    <a href="<%= request.getContextPath() %>/logout">Logout</a>
</header>

<div class="container">

    <h2>Welcome, <%= session.getAttribute("user") %>!</h2>

    <p>Select a section to manage hospital records.</p>

    <div class="cards">

        <div class="card">
            <h3>Patient Management</h3>
            <p>Add and view patient records.</p>
            <a href="<%= request.getContextPath() %>/patients">View Patients</a>
        </div>

        <div class="card">
            <h3>Doctor Management</h3>
            <p>Manage doctor information.</p>
            <a href="<%= request.getContextPath() %>/doctors">View Doctors</a>
        </div>

        <div class="card">
            <h3>Appointment Management</h3>
            <p>Manage patient appointments.</p>
            <a href="<%= request.getContextPath() %>/appointments">View Appointments</a>
        </div>

    </div>

</div>

</body>
</html>
