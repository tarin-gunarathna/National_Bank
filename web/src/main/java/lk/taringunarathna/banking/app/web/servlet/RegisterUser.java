package lk.taringunarathna.banking.app.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.mail.WelcomeMail;
import lk.taringunarathna.banking.app.core.model.Status;
import lk.taringunarathna.banking.app.core.model.User;
import lk.taringunarathna.banking.app.core.model.UserAccount;
import lk.taringunarathna.banking.app.core.model.UserType;
import lk.taringunarathna.banking.app.core.provider.MailServiceProvider;
import lk.taringunarathna.banking.app.core.service.UserAccountService;
import lk.taringunarathna.banking.app.core.service.UserService;
import lk.taringunarathna.banking.app.core.util.Encryption;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Random;

@WebServlet("/admin/registerUser")
public class RegisterUser extends HttpServlet {

    @EJB
    private UserService userService;

    @EJB
    private UserAccountService accountService;

    private final Random random = new Random();

    private int generateUniqueAccountNumber() {
        int acc;
        do {
            acc = 1000000000 + random.nextInt(Integer.MAX_VALUE - 1000000000); // 10-digit number
        } while (accountService.getAccountByAccountNumber(acc) != null);
        return acc;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        JsonObject json = new Gson().fromJson(request.getReader(), JsonObject.class);
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        String name = json.get("name").getAsString();
        String email = json.get("email").getAsString();
        String username = json.get("username").getAsString();
        String contact = json.get("contact").getAsString();
        String password = json.get("password").getAsString();

        if (userService.getUserByUsername(username) != null) {
            out.print(errorResponse("Username already exists."));
            return;
        }
        if (userService.getUserByEmail(email) != null) {
            out.print(errorResponse("Email already exists."));
            return;
        }
        if (userService.getUserByContact(contact) != null) {
            out.print(errorResponse("Contact number already exists."));
            return;
        }

        try {


            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(Encryption.encrypt(password));
            user.setContact(contact);
            user.setUserType(UserType.USER);

            userService.addUser(user);

            int accountNumber = generateUniqueAccountNumber();

            System.out.println(accountNumber);

            try {

                UserAccount account = new UserAccount();
                account.setUser(userService.getUserByEmail(email));
                account.setAccountNumber(accountNumber);
                account.setAccountBalance(BigDecimal.ZERO);
                account.setAccountStatus(Status.ACTIVE);

                accountService.createAccount(account);

            } catch (RuntimeException e) {
                System.out.println("UserAccount exceprion coming out: "+e.getMessage());
            }

            WelcomeMail mail = new WelcomeMail(email,username,accountNumber,password);
            MailServiceProvider.getInstance().sendMail(mail);

            JsonObject success = new JsonObject();
            success.addProperty("success", true);
            success.addProperty("message", "User registered successfully!");
            out.print(success);
        } catch (Exception e) {
            e.printStackTrace();
            out.print(errorResponse("An unexpected error occurred. Please try again."));
        }
    }

    private String errorResponse(String msg) {
        JsonObject error = new JsonObject();
        error.addProperty("success", false);
        error.addProperty("message", msg);
        return error.toString();
    }

}
