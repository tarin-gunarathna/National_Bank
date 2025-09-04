package lk.taringunarathna.banking.app.ejb.bean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.taringunarathna.banking.app.core.model.TransactionRecord;

import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class TransactionRepository {

    @PersistenceContext
    private EntityManager em;

    public void save(TransactionRecord record) {
        em.persist(record);
    }

    public TransactionRecord update(TransactionRecord record) {
        TransactionRecord merged = em.merge(record);
        em.flush();
        return merged;
    }

    public TransactionRecord findById(Long id) {
        return em.find(TransactionRecord.class, id);
    }

    public List<TransactionRecord> findPendingBefore(LocalDateTime time) {
        return em.createQuery(
                "SELECT t FROM TransactionRecord t WHERE t.status = 'PENDING' AND t.timestamp <= :time",
                TransactionRecord.class
        ).setParameter("time", time).getResultList();
    }
}
