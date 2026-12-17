
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hospital Management - Register</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #eef2f7;
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
    margin: 0;
}

.register-container {
    background: white;
    padding: 35px;
    width: 350px;
    border-radius: 10px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

h2 {
    text-align: center;
    color: #1e3a5f;
}

input {
    width: 100%;
    padding: 11px;
    margin: 10px 0;
    box-sizing: border-box;
}

button {
    width: 100%;
    padding: 12px;
    background: #2563eb;
    color: white;
    border: none;
    cursor: pointer;
    border-radius: 5px;
}

.error {
    color: red;
    text-align: center;
}
</style>
</head>

<body>

<div class="register-container">

    <h2>Create Account</h2>

    <% if (request.getAttribute("errorMessage") != null) { %>
        <p class="error">
            <%= request.getAttribute("errorMessage") %>
        </p>
    <% } %>

    <form action="<%= request.getContextPath() %>/register"
          method="post">

        <input type="text"
               name="username"
               placeholder="Enter Username"
               required>

        <input type="password"
               name="password"
               placeholder="Create Password"
               required>

        <button type="submit">Register</button>

    </form>

    <p style="text-align:center;">
        Already have an account?
        <a href="login.jsp">Login here</a>
    </p>

</div>

</body>
</html>
