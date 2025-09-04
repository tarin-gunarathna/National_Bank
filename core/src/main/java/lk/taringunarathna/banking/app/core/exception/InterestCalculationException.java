package lk.taringunarathna.banking.app.core.exception;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class InterestCalculationException extends RuntimeException {
    public InterestCalculationException(String message, Throwable cause) {
        super(message, cause);
    }
}
