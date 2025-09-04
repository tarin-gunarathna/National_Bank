package lk.taringunarathna.banking.app.web.servlet;

import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.model.User;
import lk.taringunarathna.banking.app.core.model.UserAccount;
import lk.taringunarathna.banking.app.core.service.UserAccountService;

import java.io.IOException;

@WebServlet("/lookup-account")
public class LookupAccount extends HttpServlet {

    @EJB
    private UserAccountService userAccountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNoParam = request.getParameter("accountNo");
        JsonObject json = new JsonObject();

        try {
            int accountNo = Integer.parseInt(accountNoParam);
            UserAccount account = userAccountService.getAccountByAccountNumber(accountNo);

            if (account != null) {
                User user = account.getUser();
                json.addProperty("name", user.getName());
                json.addProperty("mobile", user.getContact());
                json.addProperty("email", user.getEmail());
                json.addProperty("found", true);
            } else {
                json.addProperty("found", false);
            }

        } catch (Exception e) {
            json.addProperty("found", false);
        }

        response.setContentType("application/json");
        response.getWriter().write(json.toString());
    }
}