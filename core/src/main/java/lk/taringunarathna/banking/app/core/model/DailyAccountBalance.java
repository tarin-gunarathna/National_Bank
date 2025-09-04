package lk.taringunarathna.banking.app.core.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "daily_account_balance")
@NamedQueries({
        @NamedQuery(name = "DailyAccountBalance.findByAccNo", query = "select d.balance from DailyAccountBalance d " +
                "where d.userAccount.accountNumber =:accountNumber and d.recordedDate between :firstDate and :lastDate"),

})
@Cacheable(false)
public class DailyAccountBalance implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_account", nullable = false)
    private UserAccount userAccount;

    @Column(nullable = false)
    private Date recordedDate;

    @Column(nullable = false)
    private BigDecimal balance;

    public DailyAccountBalance() {}

    public DailyAccountBalance(Long id, UserAccount userAccount, Date recordedDate, BigDecimal balance) {
        this.id = id;
        this.userAccount = userAccount;
        this.recordedDate = recordedDate;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }

    public void setUserAccount(UserAccount userAccount) {
        this.userAccount = userAccount;
    }

    public Date getRecordedDate() {
        return recordedDate;
    }

    public void setRecordedDate(Date recordedDate) {
        this.recordedDate = recordedDate;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
