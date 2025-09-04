package lk.taringunarathna.banking.app.web.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.authentication.mechanism.http.AuthenticationParameters;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lk.taringunarathna.banking.app.interceptor.LoginHandlerService;
import lk.taringunarathna.banking.app.core.model.User;
import lk.taringunarathna.banking.app.core.service.UserService;
import lk.taringunarathna.banking.app.core.util.Encryption;

import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/login")
public class Login extends HttpServlet {

    @Inject
    private SecurityContext securityContext;

    @EJB
    private UserService userSessionBean;

    @Inject
    private LoginHandlerService loginHandlerService;


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("doPost awaaaa...............................");

        Gson gson = new Gson();

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        BufferedReader reader = request.getReader();
        JsonObject jsonRequest = gson.fromJson(reader, JsonObject.class);

        String username = jsonRequest.get("username").getAsString();
        String password = jsonRequest.get("password").getAsString();

        System.out.println("username: " + username);

        String encryptedPassword = Encryption.encrypt(password);

        JsonObject jsonResponse = new JsonObject();


        AuthenticationStatus status = securityContext.authenticate(
                request,
                response,
                AuthenticationParameters.withParams().credential(new UsernamePasswordCredential(username, encryptedPassword))
        );

        System.out.println("status: " + status.toString());

        switch (status) {
            case SUCCESS:
                jsonResponse.addProperty("success", true);
                jsonResponse.addProperty("message", "Login successful");

                // interceptors
                loginHandlerService.handleLogin(username);

                System.out.println("👤 Caller Principal: " + securityContext.getCallerPrincipal().getName());
                System.out.println("🔐 is ADMIN: " + securityContext.isCallerInRole("ADMIN"));
                System.out.println("🔐 is USER: " + securityContext.isCallerInRole("USER"));

                User user = userSessionBean.getUserByUsername(username);
                System.out.println("user userRole: " + user.getUserType().name());

                if (user.getUserType().name().equals("ADMIN")) {
                    jsonResponse.addProperty("redirect", request.getContextPath() + "/admin/loadUsers");
                } else if (user.getUserType().name().equals("USER")) {
                    jsonResponse.addProperty("redirect", request.getContextPath() + "/user/user-dashboard.jsp");
                } else {
                    jsonResponse.addProperty("redirect", "access-denied.jsp");
                }
                System.out.println("REDIRECT PATH >>> " + jsonResponse.get("redirect"));

                HttpSession session = request.getSession(true);
                session.setAttribute("username", user.getUsername());
                response.setStatus(HttpServletResponse.SC_OK);
                break;


            case SEND_CONTINUE:
                return;

            case SEND_FAILURE:
                jsonResponse.addProperty("success", false);
                jsonResponse.addProperty("message", "Authentication failed");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

                break;
        }


        response.getWriter().write(gson.toJson(jsonResponse));
    }
}