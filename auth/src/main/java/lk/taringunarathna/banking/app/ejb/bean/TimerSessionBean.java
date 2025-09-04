package lk.taringunarathna.banking.app.ejb.bean;

import jakarta.annotation.Priority;
import jakarta.annotation.Resource;
import jakarta.ejb.*;
import jakarta.enterprise.inject.Alternative;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.taringunarathna.banking.app.core.model.TransactionRecord;
import lk.taringunarathna.banking.app.core.model.UserAccount;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Stateless
public class TimerSessionBean {

    @PersistenceContext
    private EntityManager em;

    @Resource
    private TimerService timerService;

    public void scheduleTransferById(Long txnId, Date runAt) {
        if (timerService == null) {
            throw new IllegalStateException("TimerService is not injected!");
        }

        TimerConfig config = new TimerConfig(txnId, false);
        timerService.createSingleActionTimer(runAt, config);
    }

    @Timeout
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void processScheduledTransfer(Timer timer) {
        Long txnId = (Long) timer.getInfo();

        TransactionRecord record = em.find(TransactionRecord.class, txnId);
        if (record == null || !"SCHEDULED".equals(record.getStatus())) return;

        try {
            UserAccount source = em.find(UserAccount.class, record.getSourceAccount().getAccountNumber());
            UserAccount dest = em.find(UserAccount.class, record.getDestinationAccount().getAccountNumber());
            BigDecimal amount = record.getAmount();

            if (source == null || dest == null || source.getAccountBalance().compareTo(amount) < 0) {
                record.setStatus("FAILED");
            } else {
                source.setAccountBalance(source.getAccountBalance().subtract(amount));
                dest.setAccountBalance(dest.getAccountBalance().add(amount));

                em.merge(source);
                em.merge(dest);
                record.setStatus("COMPLETED");
            }

            em.merge(record);

        } catch (Exception e) {
            e.printStackTrace();
            if (record != null) {
                record.setStatus("FAILED");
                em.merge(record);
            }
        }
    }
}