<%@ page import="java.security.Principal" %><%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/8/2025
  Time: 8:14 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <link rel="stylesheet" href="http://code.jquery.com/ui/1.8.23/themes/smoothness/jquery-ui.css" type="text/css" />
  <script src="http://code.jquery.com/ui/1.8.23/jquery-ui.min.js"></script>

  <link rel="stylesheet" href="css/style.css">

<head>
    <title>National Bank | Login</title>
</head>
<body>

<%
  Principal user = request.getUserPrincipal();

  if (user != null) {
    if (request.isUserInRole("ADMIN")) {
      response.sendRedirect(request.getContextPath()+"/admin/admin-dashboard.jsp");
    } else if (request.isUserInRole("USER")) {
      response.sendRedirect(request.getContextPath()+"/user/user-dashboard.jsp");
    } else {
      response.sendRedirect("access-denied.jsp");
    }
  }
%>

  <div class="login-container">
    <h2>National Bank Login</h2>
    <form id="login-form">

      <label for="username">👤 Username:</label>
      <input type="text" id="username" required placeholder="Enter username">

      <label for="password">🔒 Password:</label>
      <input type="password" id="password" required placeholder="Enter password">

      <button type="submit" id="login-btn">Login</button>
      <p id="error-message" class="error-message"></p>
    </form>
  </div>

  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
  <script src="JS/login.js"></script>
</body>
</html>
