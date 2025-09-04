package lk.taringunarathna.banking.app.interceptor;

import jakarta.annotation.Priority;
import jakarta.ejb.EJB;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import lk.taringunarathna.banking.app.annotation.Loggin;

@Loggin
@Interceptor
@Priority(1)
public class LogginInterceptor {

    @EJB
    private LoginLogService loginLogService;

    @AroundInvoke
    public Object intercept(InvocationContext ic) throws Exception {
        String methodName = ic.getMethod().getName();
        String className = ic.getTarget().getClass().getSimpleName();

        System.out.println("🔍 Intercepting " + className + "#" + methodName);

        Object result = ic.proceed();

        loginLogService.log(className, methodName);

        return result;
    }
}