package lk.taringunarathna.banking.app.core.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_records")
@NamedQueries({
        @NamedQuery(name = "TransactionRecord.findByUsername", query = "SELECT t FROM TransactionRecord t " +
                        "WHERE t.sourceAccount.user.username = :username " +
                        "OR t.destinationAccount.user.username = :username " +
                        "ORDER BY t.timestamp DESC"
        )
})

@Cacheable(false)
public class TransactionRecord implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "source_account", nullable = false)
    private UserAccount sourceAccount;

    @ManyToOne
    @JoinColumn(name = "destination_account", nullable = false)
    private UserAccount destinationAccount;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false)
    private String status;

    public TransactionRecord() {}

    public TransactionRecord(UserAccount sourceAccount, UserAccount destinationAccount, BigDecimal amount, LocalDateTime timestamp, String status) {
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
        this.timestamp = timestamp;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserAccount getSourceAccount() {
        return sourceAccount;
    }

    public void setSourceAccount(UserAccount sourceAccount) {
        this.sourceAccount = sourceAccount;
    }

    public UserAccount getDestinationAccount() {
        return destinationAccount;
    }

    public void setDestinationAccount(UserAccount destinationAccount) {
        this.destinationAccount = destinationAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
