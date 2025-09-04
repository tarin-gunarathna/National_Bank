package lk.taringunarathna.banking.app.interceptor;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.taringunarathna.banking.app.core.model.LoginLog;

@Stateless
public class LoginLogService {

    @PersistenceContext
    private EntityManager em;

    public void log(String className, String methodName) {
        LoginLog log = new LoginLog(className, methodName);
        em.persist(log);
    }
}