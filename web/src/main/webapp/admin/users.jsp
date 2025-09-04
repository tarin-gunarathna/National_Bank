<%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/13/2025
  Time: 10:59 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Users | National Banking System</title>
    <link rel="stylesheet" href="../css/admin-users.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
<header>
    <h1>National Bank Dashboard</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/admin/loadUsers">Dashboard</a>
        <a href="register-user.jsp">Register User</a>
        <a href="#" onclick="logout()">Logout</a>
    </nav>
</header>
<section class="container">
    <h2><i class="fas fa-users"></i> All Users</h2>
    <table class="user-table">
        <thead>
        <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Mobile</th>
            <th>Account Number</th>
            <th>Current Balance</th>
            <th>Status</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${users}">
            <tr>
                <td>${user.user.name}</td>
                <td>${user.user.email}</td>
                <td>${user.user.contact}</td>
                <td>${user.accountNumber}</td>
                <td>Rs. ${user.accountBalance}</td>
                <td>
                    <c:choose>
                        <c:when test="${user.accountStatus == 'ACTIVE'}">
                            <button class="active-btn" onclick="changeStatus(${user.accountNumber})">
                                <i class="fas fa-check-circle"></i> ACTIVE
                            </button>
                        </c:when>
                        <c:otherwise>
                            <button class="inactive-btn" onclick="changeStatus(${user.accountNumber})">
                                <i class="fas fa-ban"></i> INACTIVE
                            </button>
                        </c:otherwise>
                    </c:choose>

                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</section>

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="../JS/admin-users.js"></script>
</body>
</html>