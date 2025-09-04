package lk.taringunarathna.banking.app.web.servlet;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.model.Status;
import lk.taringunarathna.banking.app.core.model.UserAccount;
import lk.taringunarathna.banking.app.core.service.UserAccountService;

import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/admin/changeStatus")
public class ChangeStatus extends HttpServlet {

    @EJB
    private UserAccountService userAccountService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject jsonResponse = new JsonObject();
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (BufferedReader reader = request.getReader()) {
            JsonObject jsonRequest = gson.fromJson(reader, JsonObject.class);

            if (jsonRequest == null || !jsonRequest.has("accountNumber")) {
                jsonResponse.addProperty("success", false);
                jsonResponse.addProperty("message", "Missing account number.");
                response.getWriter().write(gson.toJson(jsonResponse));
                return;
            }

            int accountNumber = jsonRequest.get("accountNumber").getAsInt();

            UserAccount userAccount = userAccountService.getAccountByAccountNumber(accountNumber);

            if (userAccount == null) {
                jsonResponse.addProperty("success", false);
                jsonResponse.addProperty("message", "Account not found.");
            } else {
                if(userAccount.getAccountStatus() == Status.ACTIVE) {
                    userAccount.setAccountStatus(Status.INACTIVE);
                }else{
                    userAccount.setAccountStatus(Status.ACTIVE);
                }

                userAccountService.updateUserAccount(userAccount);

                jsonResponse.addProperty("success", true);
                jsonResponse.addProperty("message", "Account status changed to INACTIVE.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            jsonResponse.addProperty("success", false);
            jsonResponse.addProperty("message", "An error occurred: " + e.getMessage());
        }

        response.getWriter().write(gson.toJson(jsonResponse));
    }
}