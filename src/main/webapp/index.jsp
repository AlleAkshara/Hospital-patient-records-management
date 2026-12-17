<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hospital Patient Records Management</title>
<style>
    * {
        box-sizing: border-box;
    }
    html, body {
        margin: 0;
        min-height: 100%;
    }
    body {
        font-family: Arial, sans-serif;
        background: #B3DDFA !important;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        text-align: center;
    }

    .container {
        width: 90%;
        max-width: 1050px;
        padding: 65px 40px;
        background: #FFFFFF;
        border-radius: 15px;
        box-shadow: 0 5px 20px rgba(0,0,0,0.10);
    }

    h1 {
        color: #1E3A5F;
        font-size: 40px;
        margin-bottom: 30px;
    }

    p {
        color: #555555;
        font-size: 20px;
        line-height: 1.6;
    }
    a {
        display: inline-block;
        padding: 15px 35px;
        margin: 20px 12px 0;
        background: #2563EB;
        color: white;
        text-decoration: none;
        border-radius: 7px;
        font-size: 18px;
    }
    a:hover {
        background: #174A9C;
    }
</style>
</head>
<body>
<div class="container">
    <h1>Hospital Management System</h1>
    <p>
        Welcome to the Hospital Patient Records Management System.
        Manage patient information, doctor details and appointments efficiently.
    </p>
    <a href="${pageContext.request.contextPath}/login.jsp">Login</a>

    <a href="${pageContext.request.contextPath}/register.jsp">Register</a>
</div>
</body>
</html>