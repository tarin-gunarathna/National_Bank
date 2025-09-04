<%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/19/2025
  Time: 11:58 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isErrorPage="true" %>
<html>
<head>
    <title>ERROR | National Banking System</title>
</head>
<body>
    <h1>An Error Occurred</h1>
    <p><strong>Exception Type:</strong> <%= exception.getClass().getName() %></p>
    <p><strong>Message:</strong> <%= exception.getMessage() %></p>
</body>
</html>
