package lk.taringunarathna.banking.app.core.service;

import jakarta.ejb.Remote;
import lk.taringunarathna.banking.app.core.model.UserAccount;

import java.util.List;

@Remote
public interface UserAccountService {
    UserAccount getAccountByUserId(Long userId);
    UserAccount getAccountByAccountNumber(int accountNumber);
    List<UserAccount> getAllUsersAccount();
    void createAccount(UserAccount account);
    void updateUserAccount(UserAccount userAccount);
}
