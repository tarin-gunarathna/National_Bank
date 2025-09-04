package lk.taringunarathna.banking.app.core.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "user_accounts")
@NamedQueries({
        @NamedQuery(name = "UserAccount.findByUserId", query = "SELECT a FROM UserAccount a WHERE a.user.id = :userId"),
        @NamedQuery(name = "UserAccount.findAll", query = "SELECT a FROM UserAccount a"),
        @NamedQuery(name = "UserAccount.findByAccountNumber", query = "SELECT ua FROM UserAccount ua WHERE ua.accountNumber = :accountNumber")
})
@Cacheable(false)
public class UserAccount implements Serializable {

    @Id
    @Column(name = "account_number", nullable = false, unique = true)
    private int accountNumber;

    @Column(nullable = false)
    private BigDecimal accountBalance = BigDecimal.ZERO;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status accountStatus = Status.ACTIVE;

    public UserAccount() {
    }

    public UserAccount(int accountNumber, BigDecimal accountBalance, User user) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.user = user;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(BigDecimal accountBalance) {
        this.accountBalance = accountBalance;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Status getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(Status accountStatus) {
        this.accountStatus = accountStatus;
    }
}
