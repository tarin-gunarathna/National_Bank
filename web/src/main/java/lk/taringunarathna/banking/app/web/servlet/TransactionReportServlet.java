package lk.taringunarathna.banking.app.web.servlet;


import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.model.TransactionRecord;
import lk.taringunarathna.banking.app.core.service.TransferService;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@WebServlet("/user/reports")
public class TransactionReportServlet extends HttpServlet {

    @EJB
    private TransferService transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Principal principal = request.getUserPrincipal();

        if (principal != null) {
            String username = principal.getName();

            try {
                List<TransactionRecord> transactions = transactionService.getTransactionsForUser(username);
                System.out.println("Transactions for user " + username + ": " + transactions.size());

                request.setAttribute("transactions", transactions);
                request.getRequestDispatcher("/user/reports-view.jsp").forward(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to load transactions.");
            }

        } else {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        }
    }
}