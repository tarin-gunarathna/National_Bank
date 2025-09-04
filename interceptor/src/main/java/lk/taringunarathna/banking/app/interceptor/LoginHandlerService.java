package lk.taringunarathna.banking.app.interceptor;

import jakarta.ejb.Stateless;
import lk.taringunarathna.banking.app.annotation.Loggin;

@Stateless
public class LoginHandlerService {

    @Loggin
    public void handleLogin(String username) {
        System.out.println("🔐 Business login logic executed for user: " + username);
    }
}