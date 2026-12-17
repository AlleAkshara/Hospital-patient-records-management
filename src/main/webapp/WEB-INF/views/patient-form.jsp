
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Patient</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #eef2f7;
    padding: 30px;
}

.container {
    max-width: 550px;
    margin: auto;
    background: white;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 3px 12px rgba(0,0,0,0.08);
}

h2 {
    text-align: center;
    color: #1e3a5f;
}

input, select, textarea {
    width: 100%;
    padding: 11px;
    margin: 9px 0 16px;
    box-sizing: border-box;
}

label {
    font-weight: bold;
}

button {
    width: 100%;
    padding: 12px;
    background: #2563eb;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

a {
    display: inline-block;
    margin-top: 15px;
}
.error {
    color: red;
}
</style>
</head>

<body>

<div class="container">

    <h2>Add Patient Details</h2>

    <% if (request.getAttribute("errorMessage") != null) { %>
        <p class="error">
            <%= request.getAttribute("errorMessage") %>
        </p>
    <% } %>

    <form action="<%= request.getContextPath() %>/patients"
          method="post">

        <label>Full Name</label>
        <input type="text" name="fullname" required>

        <label>Date of Birth</label>
        <input type="date" name="dob" required>

        <label>Gender</label>
        <select name="gender" required>
            <option value="">Select Gender</option>
            <option value="Male">Male</option>
            <option value="Female">Female</option>
            <option value="Other">Other</option>
        </select>

        <label>Blood Group</label>
        <select name="bloodGroup" required>
            <option value="">Select Blood Group</option>
            <option value="A+">A+</option>
            <option value="A-">A-</option>
            <option value="B+">B+</option>
            <option value="B-">B-</option>
            <option value="O+">O+</option>
            <option value="O-">O-</option>
            <option value="AB+">AB+</option>
            <option value="AB-">AB-</option>
        </select>

        <label>Phone</label>
        <input type="tel" name="phone" required>

        <label>Email</label>
        <input type="email" name="email">

        <label>Address</label>
        <textarea name="address" rows="3"></textarea>

        <label>Emergency Contact</label>
        <input type="tel" name="emergencyContact">

        <button type="submit">Save Patient</button>

    </form>

    <a href="<%= request.getContextPath() %>/patients">
        Back to Patient Records
    </a>

</div>

</body>
</html>
