<%@ page import="lk.taringunarathna.banking.app.core.model.UserAccount" %>
<%@ page import="lk.taringunarathna.banking.app.core.model.User" %>
<%@ page import="javax.naming.NamingException" %>
<%@ page import="lk.taringunarathna.banking.app.core.service.UserAccountService" %>
<%@ page import="lk.taringunarathna.banking.app.core.service.UserService" %>
<%@ page import="javax.naming.InitialContext" %><%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 7/9/2025
  Time: 1:05 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Transactions | National Bank</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        .info-card {
            background: #f3f3f3;
            padding: 10px;
            border-radius: 6px;
            border: 1px solid #ccc;
        }
    </style>

</head>
<body>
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
<header>
    <h1>Transactions</h1>
    <nav>
        <a href="user-dashboard.jsp">Dashboard</a>
        <a href="reports-view.jsp">Reports</a>
        <a href="http://localhost:8080/national-banking-system/logout">Logout</a>
    </nav>
</header>
<main>
    <%--  <section class="card">--%>
    <%--    <h2>Recent Transactions</h2>--%>
    <%--    <ul class="transactions-list">--%>
    <%--      <li><strong>Scheduled transfer:</strong> Rs. 10,000 on <em>2025-07-10</em></li>--%>
    <%--      <li><strong>Interest credited:</strong> Rs. 500 on <em>2025-07-01</em></li>--%>
    <%--    </ul>--%>
    <%--  </section>--%>

    <section class="card">
        <h3>📅 Schedule New Transfer</h3>
        <form id="scheduleForm">

            <label for="amount">Your Account No:</label>
            <input type="number" id="sourceAccountNo" placeholder="" value="${account.accountNumber}" readonly>

            <label for="amount"> Destination Account No:</label>
            <input type="number" id="destinationAccountNo" required placeholder="Enter Destination Account No">

            <div id="destinationDetails" class="info-card" style="display:none; margin-top:10px; margin-bottom: 15px;">
                <p><strong>Name:</strong> <span id="destName"></span></p>
                <p><strong>Mobile:</strong> <span id="destMobile"></span></p>
                <p><strong>Email:</strong> <span id="destEmail"></span></p>
            </div>

            <label for="amount">💰 Amount:</label>
            <input type="number" id="amount" required placeholder="Enter amount (Rs.)">

                <div style="display: flex; text-align: left; margin-top: 10px;">
                    <input type="checkbox" id="scheduleCheckbox" onchange="toggleScheduleFields()"> Schedule for a specific time
                </div>

            <div id="scheduleFields" style="display:none;">
                <label for="date">📆 Date:</label>
                <input type="date" id="date">

                <label for="time">⏰ Time:</label>
                <input type="time" id="time">
            </div>



            <button type="submit" id="normalTransferBtn">✅ Normal Transfer</button>
            <button type="submit" id="scheduleTransferBtn" style="display:none;">📅 Schedule Transfer</button>

        </form>
        <p id="confirmation"></p>
    </section>

    <!-- OTP Modal -->
    <%--  <div id="otpModal" style="display:none;">--%>
    <%--    <h3>Enter OTP</h3>--%>
    <%--    <input type="text" id="otpInput" placeholder="Enter OTP" />--%>
    <%--    <button id="verifyOtpBtn">Verify OTP</button>--%>
    <%--    <p id="otpStatus"></p>--%>
    <%--  </div>--%>


    <div id="modal" class="modal hidden">
        <div class="modal-content">
            <span class="close-btn" onclick="closeModal()">&times;</span>
            <h2>Transfer Scheduled ✅</h2>
            <p id="modal-message"></p>
        </div>
    </div>
</main>


<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="../JS/transfer-script.js"></script>

<script>
    function toggleScheduleFields() {
        const checkbox = document.getElementById('scheduleCheckbox');
        const fields = document.getElementById('scheduleFields');
        const normalBtn = document.getElementById('normalTransferBtn');
        const scheduleBtn = document.getElementById('scheduleTransferBtn');

        if (checkbox.checked) {
            fields.style.display = 'block';
            normalBtn.style.display = 'none';
            scheduleBtn.style.display = 'inline-block';
        } else {
            fields.style.display = 'none';
            normalBtn.style.display = 'inline-block';
            scheduleBtn.style.display = 'none';
        }
    }



    function logout() {
        sessionStorage.clear();
        window.location.href = 'login.html';
    }

    document.getElementById('scheduleForm').addEventListener('submit', function (e) {
        e.preventDefault();
        const amount = document.getElementById('amount').value;
        const date = document.getElementById('date').value;
        const time = document.getElementById('time').value;
        const message = `A fund transfer of Rs. ${amount} has been scheduled for ${date} at ${time}.`;

        document.getElementById('modal-message').textContent = message;
        document.getElementById('modal').classList.remove('hidden');
    });

    function closeModal() {
        document.getElementById('modal').classList.add('hidden');
        document.getElementById('scheduleForm').reset();
    }
</script>
</body>
</html>
