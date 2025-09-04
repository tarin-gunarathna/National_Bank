<%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/9/2025
  Time: 1:07 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>


<html>
<head>
    <meta charset="UTF-8">
    <title>Reports | National Bank</title>
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<header>
    <h1>Reports</h1>
    <nav>
        <a href="user-dashboard.jsp">Dashboard</a>
        <a href="transactions.jsp">Transactions</a>
        <a href="http://localhost:8080/national-banking-system/logout">Logout</a>
    </nav>
</header>
<main>
    <section class="card">
        <h2>Monthly Financial Summary</h2>

        <p>Total transactions: ${fn:length(transactions)}</p>
        <ul class="transactions-list">
            <c:forEach var="tx" items="${transactions}">
                <li>
                    <strong>${tx.timestamp}</strong> –
                    Rs. ${tx.amount} –
                    Status: ${tx.status} <br/>
                    From: ${tx.sourceAccount.accountNumber}
                    To: ${tx.destinationAccount.accountNumber}
                    <br/>
                    <a href="${pageContext.request.contextPath}/transaction-pdf?id=${tx.id}" target="_blank">Download PDF</a>
                </li>
            </c:forEach>


        </ul>

    </section>
</main>
<script>
    function logout() {
        sessionStorage.clear();
        window.location.href = 'login.html';
    }
</script>
</body>
</html>
