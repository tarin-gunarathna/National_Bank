package lk.taringunarathna.banking.app.core.service;

import jakarta.ejb.Remote;
import lk.taringunarathna.banking.app.core.model.TransactionRecord;

import java.time.LocalDateTime;
import java.util.List;

@Remote
public interface TransferService {
    boolean transferAmount(int sourceAccountNumber, int destinationAccountNumber, double amount);
    boolean scheduleTransfer(int sourceAccountNo, int destinationAccountNo, double amount, LocalDateTime scheduledTime);
    List<TransactionRecord> getTransactionsForUser(String username);
    TransactionRecord getTransactionById(long id);

}

