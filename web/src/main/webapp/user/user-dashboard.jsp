<%@ page import="lk.taringunarathna.banking.app.core.model.User" %>
<%@ page import="javax.naming.InitialContext" %>
<%@ page import="lk.taringunarathna.banking.app.core.service.UserService" %>
<%@ page import="javax.naming.NamingException" %>
<%@ page import="lk.taringunarathna.banking.app.core.model.UserAccount" %>
<%@ page import="lk.taringunarathna.banking.app.core.service.UserAccountService" %><%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/8/2025
  Time: 9:51 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard | National Bank</title>
    <link rel="stylesheet" href="../css/user-dashboard.css">
</head>
<body>
<header>
    <h1>Dashboard</h1>
    <nav>
        <a href="transactions.jsp">Transactions</a>
        <a href="${pageContext.request.contextPath}/user/reports">Reports</a>
        <a href="http://localhost:8080/national-banking-system/logout">Logout</a>
    </nav>
</header>

<main>
    <%
        User user = new User();
        UserAccount account = new UserAccount();

        try {
            HttpSession sessions = request.getSession(false);
            String username = (sessions != null) ? (String) sessions.getAttribute("username") : null;

            if (username != null) {
                InitialContext ic = new InitialContext();

                UserService userService = (UserService) ic.lookup("lk.taringunarathna.banking.app.core.service.UserService");
                user = userService.getUserByUsername(username);
                pageContext.setAttribute("user", user);

                if (user != null) {
                    UserAccountService accountService = (UserAccountService) ic.lookup("lk.taringunarathna.banking.app.core.service.UserAccountService");
                    account = accountService.getAccountByUserId(user.getId());
                    pageContext.setAttribute("account", account);
                }
            }
        } catch (NamingException e) {
            throw new RuntimeException("Service lookup failed", e);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching user or account data", e);
        }
    %>

    <section class="account-status-banner">
        <h2>🏦 Active Account</h2>
        <p>Status: <span class="active-tag">${account.accountStatus}</span></p>
    </section>

    <section class="card welcome-card">
        <h2>Welcome to National Bank</h2>
        <p>Use the navigation above to access your banking services.</p>
    </section>

    <section class="user-info">
        <h3>Your Account Summary</h3>
        <div class="info-grid">
            <div class="info-box">
                <label>Account Number:</label>
                <span>${account.accountNumber}</span>
            </div>
            <div class="info-box">
                <label>Total Balance:</label>
                <span>Rs. ${account.accountBalance}</span>
            </div>
            <div class="info-box">
                <label>Full Name:</label>
                <span>${user.name}</span>
            </div>
            <div class="info-box">
                <label>Username:</label>
                <span>${user.username}</span>
            </div>
            <div class="info-box">
                <label>Email:</label>
                <span>${user.email}</span>
            </div>
            <div class="info-box">
                <label>Contact:</label>
                <span>${user.contact}</span>
            </div>
        </div>
    </section>
</main>

<script>
    function logout() {
        sessionStorage.clear();
        window.location.href = '../index.jsp';
    }
</script>
</body>
</html>

