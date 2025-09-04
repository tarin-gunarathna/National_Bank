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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/scheduleTransfer")
public class ScheduleTransfer extends HttpServlet {

    @EJB
    private TransferService transferService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("In doPost method of ScheduleTransfer");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Gson gson = new Gson();
        JsonObject jsonResponse = new JsonObject();

        try (BufferedReader reader = request.getReader()) {
            JsonObject jsonRequest = gson.fromJson(reader, JsonObject.class);

            int sourceAccountNo = jsonRequest.get("sourceAccountNo").getAsInt();
            int destinationAccountNo = jsonRequest.get("destinationAccountNo").getAsInt();
            double amount = jsonRequest.get("amount").getAsDouble();
            String date = jsonRequest.get("date").getAsString();
            String time = jsonRequest.get("time").getAsString();

            System.out.println("DATE: " + date + " TIME: " + time);

            LocalDateTime scheduledDateTime = LocalDateTime.parse(date + " " + time, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            System.out.println("SCHEDULE DATE: " + scheduledDateTime);

            boolean success = transferService.scheduleTransfer(sourceAccountNo, destinationAccountNo, amount, scheduledDateTime);

            if (success) {
                jsonResponse.addProperty("success", true);
                jsonResponse.addProperty("message", "Scheduled transfer saved successfully.");
            } else {
                jsonResponse.addProperty("success", false);
                jsonResponse.addProperty("message", "Failed to schedule the transfer.");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }

        } catch (Exception e) {
            e.printStackTrace();
            jsonResponse.addProperty("success", false);
            jsonResponse.addProperty("message", "Error: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }

        response.getWriter().write(gson.toJson(jsonResponse));
    }
}
