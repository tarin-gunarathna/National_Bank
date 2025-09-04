package lk.taringunarathna.banking.app.ejb.bean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.taringunarathna.banking.app.core.model.UserAccount;
import lk.taringunarathna.banking.app.core.service.UserAccountService;

import java.util.List;

@Stateless
public class UserAccountSessionBean implements UserAccountService {

    @PersistenceContext(unitName = "AppPU")
    private EntityManager em;

    @Override
    public UserAccount getAccountByUserId(Long userId) {
        return em.createNamedQuery("UserAccount.findByUserId", UserAccount.class)
                .setParameter("userId", userId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public UserAccount getAccountByAccountNumber(int accountNumber) {
        UserAccount account = em.find(UserAccount.class, accountNumber);
        if (account == null) {
            return null;
        }
        return account;
    }

    @Override
    public List<UserAccount> getAllUsersAccount() {
        return em.createNamedQuery("UserAccount.findAll", UserAccount.class).getResultList();
    }

    @Override
    public void createAccount(UserAccount account) {
        System.out.println("AWA AWA AWA ....");
        System.out.println(account.getUser()+" "+account.getAccountNumber() + " "+account.getAccountBalance() + " " +account.getAccountStatus());
        System.out.println("User details from UserAccountSessionBean" + account.getUser().getUsername() + " " + account.getAccountNumber() + " " + account.getUser().getEmail() + " " + account.getUser().getId());
        em.persist(account);
        System.out.println(account.getAccountNumber());
    }

    @Override
    public void updateUserAccount(UserAccount userAccount) {
        em.merge(userAccount);
    }

}
