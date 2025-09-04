package lk.taringunarathna.banking.app.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.service.TransferService;

import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/fundTransfer")
public class FundTransfer extends HttpServlet {

    @EJB
    private TransferService transferService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        BufferedReader reader = request.getReader();
        Gson gson = new Gson();
        JsonObject jsonRequest = gson.fromJson(reader, JsonObject.class);
        JsonObject jsonResponse = new JsonObject();

        try {
            int sourceAccountNo = jsonRequest.get("sourceAccountNo").getAsInt();
            int destinationAccountNo = jsonRequest.get("destinationAccountNo").getAsInt();
            double amount = jsonRequest.get("amount").getAsDouble();

            boolean success = transferService.transferAmount(sourceAccountNo, destinationAccountNo, amount);

            if (success) {
                jsonResponse.addProperty("success", true);
                jsonResponse.addProperty("message", "Transfer successful.");
            } else {
                jsonResponse.addProperty("success", false);
                jsonResponse.addProperty("message", "Transfer failed. Check balance or account details.");
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (Exception e) {
            jsonResponse.addProperty("success", false);
            jsonResponse.addProperty("message", "Error: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

        response.getWriter().write(gson.toJson(jsonResponse));
    }
}
