package lk.taringunarathna.banking.app.web.servlet;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.model.UserAccount;
import lk.taringunarathna.banking.app.core.service.UserAccountService;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@WebServlet("/admin/loadUsers")
public class LoadUsers extends HttpServlet {

    @EJB
    private UserAccountService userAccountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Principal principal = request.getUserPrincipal();

        if (principal != null) {

            try {
                List<UserAccount> users = userAccountService.getAllUsersAccount();
                request.setAttribute("users", users);

                System.out.println("System Users " + users);
                request.getRequestDispatcher("/admin/users.jsp").forward(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to load users.");
            }

        } else {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        }
    }
}