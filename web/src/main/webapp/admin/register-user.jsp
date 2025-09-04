<%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/13/2025
  Time: 8:56 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register User | Admin Panel</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .form-group {
            margin-bottom: 15px;
        }

        input[type="text"], input[type="email"], input[type="password"], input[type="number"] {
            width: 100%;
            padding: 8px;
            border-radius: 4px;
            border: 1px solid #ccc;
        }

        .card {
            background: #ffffff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            max-width: 500px;
            margin: 30px auto;
        }

        h2 {
            margin-bottom: 20px;
            color: #333;
        }

        button {
            background-color: #007bff;
            color: white;
            padding: 10px 18px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        button:hover {
            background-color: #0056b3;
        }

        .success {
            color: green;
        }

        .error {
            color: red;
        }
    </style>
</head>
<body>
<header>
    <h1>Admin Panel</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/admin/loadUsers">Dashboard</a>
        <a href="register-user.jsp">Register User</a>
        <a href="#">Logout</a>
    </nav>
</header>

<main>
    <section class="card">
        <h2>Register New User</h2>
        <form id="registerForm">
            <div class="form-group">
                <label for="name">👤 Name:</label>
                <input type="text" id="name" name="name" required placeholder="Enter full name">
            </div>

            <div class="form-group">
                <label for="username">👤 Username:</label>
                <input type="text" id="username" name="name" required placeholder="Enter Username">
            </div>

            <div class="form-group">
                <label for="email">📧 Email:</label>
                <input type="email" id="email" name="email" required placeholder="Enter email address">
            </div>

            <div class="form-group">
                <label for="contact">📞 Contact No:</label>
                <input type="text" id="contact" name="contact" required placeholder="Enter contact number">
            </div>

            <div class="form-group">
                <label for="password">🔐 Password:</label>
                <input type="password" id="password" name="password" required placeholder="Enter password">
            </div>

            <button type="submit">➕ Register</button>
        </form>

        <p id="statusMessage"></p>
    </section>
</main>



<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="../JS/register-user-script.js"></script>

</body>
</html>

