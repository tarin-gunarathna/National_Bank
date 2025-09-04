package lk.taringunarathna.banking.app.ejb.bean;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.taringunarathna.banking.app.core.model.TransactionRecord;
import lk.taringunarathna.banking.app.core.model.UserAccount;
import lk.taringunarathna.banking.app.core.service.TransferService;
import lk.taringunarathna.banking.app.core.service.UserAccountService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class TransferSessionBean implements TransferService {

    @PersistenceContext
    private EntityManager em;

    @EJB
    private UserAccountService userAccountService;

    @EJB
    private TimerSessionBean timerBean;

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public boolean transferAmount(int sourceAccountNumber, int destinationAccountNumber, double amount) {
        UserAccount source = userAccountService.getAccountByAccountNumber(sourceAccountNumber);
        UserAccount destination = userAccountService.getAccountByAccountNumber(destinationAccountNumber);

        BigDecimal transferAmount = BigDecimal.valueOf(amount);

        TransactionRecord record = new TransactionRecord();
        record.setSourceAccount(source);
        record.setDestinationAccount(destination);
        record.setAmount(transferAmount);
        record.setTimestamp(LocalDateTime.now());

        try {
            if (source == null || destination == null) {
                record.setStatus("FAILED");
                em.persist(record);
                return false;
            }

            if (source.getAccountBalance().compareTo(transferAmount) < 0) {
                record.setStatus("FAILED");
                em.persist(record);
                return false;
            }

            // Perform transfer
            source.setAccountBalance(source.getAccountBalance().subtract(transferAmount));
            destination.setAccountBalance(destination.getAccountBalance().add(transferAmount));

            em.merge(source);
            em.merge(destination);

            record.setStatus("COMPLETED");
            em.persist(record);
            return true;

        } catch (Exception e) {
            record.setStatus("FAILED");
            em.persist(record);
            e.printStackTrace();
            throw new RuntimeException("Transfer failed: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean scheduleTransfer(int sourceAccountNo, int destinationAccountNo, double amount, LocalDateTime scheduledTime) {
        try {
            UserAccount source = em.find(UserAccount.class, sourceAccountNo);
            UserAccount dest = em.find(UserAccount.class, destinationAccountNo);
            BigDecimal amt = BigDecimal.valueOf(amount);

            if (source == null || dest == null) return false;

            TransactionRecord scheduledTxn = new TransactionRecord();
            scheduledTxn.setSourceAccount(source);
            scheduledTxn.setDestinationAccount(dest);
            scheduledTxn.setAmount(amt);
            scheduledTxn.setTimestamp(scheduledTime);
            scheduledTxn.setStatus("SCHEDULED");

            em.persist(scheduledTxn);
            em.flush();

            timerBean.scheduleTransferById(scheduledTxn.getId(), java.sql.Timestamp.valueOf(scheduledTime));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<TransactionRecord> getTransactionsForUser(String username) {
        return em.createNamedQuery("TransactionRecord.findByUsername", TransactionRecord.class)
                .setParameter("username", username)
                .getResultList();
    }

    @Override
    public TransactionRecord getTransactionById(long id) {
        return em.find(TransactionRecord.class, id);
    }
}
