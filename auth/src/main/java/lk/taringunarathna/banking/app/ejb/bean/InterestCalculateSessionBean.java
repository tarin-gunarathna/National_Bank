package lk.taringunarathna.banking.app.ejb.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.ejb.*;
import jakarta.ejb.Timer;
import jakarta.persistence.*;
import lk.taringunarathna.banking.app.core.model.*;
import lk.taringunarathna.banking.app.core.exception.InterestCalculationException;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Singleton
@Startup
public class InterestCalculateSessionBean {

    @PersistenceContext
    private EntityManager em;

    @Resource
    private TimerService timerService;

    @PostConstruct
    public void initTimers() {
        ScheduleExpression daily = new ScheduleExpression()
                .hour(22).minute(25).second(0).timezone("Asia/Colombo");

        timerService.createCalendarTimer(daily, new TimerConfig("DAILY_CAPTURE", false));

        ScheduleExpression monthly = new ScheduleExpression()
                .dayOfMonth("12").hour(22).minute(25).second(10).timezone("Asia/Colombo");

        timerService.createCalendarTimer(monthly, new TimerConfig("MONTHLY_INTEREST", false));
    }

    @Timeout
    public void executeScheduledTask(Timer timer) {
        String task = (String) timer.getInfo();

        if ("DAILY_CAPTURE".equals(task)) {
            captureDailyBalances();
        } else if ("MONTHLY_INTEREST".equals(task)) {
            try {
                calculateMonthlyInterest();
            } catch (InterestCalculationException e) {
                System.err.println("❌ Interest calculation failed: " + e.getMessage());
                // Optionally log to database or notify admin
            }
        }
    }

    private void captureDailyBalances() {
        List<UserAccount> accounts = em.createQuery("SELECT ua FROM UserAccount ua", UserAccount.class).getResultList();
        Date now = new Date();

        for (UserAccount acc : accounts) {
            DailyAccountBalance record = new DailyAccountBalance();
            record.setUserAccount(acc);
            record.setRecordedDate(now);
            record.setBalance(acc.getAccountBalance());

            em.persist(record);
        }
    }

    private void calculateMonthlyInterest() {
        try {
            List<UserAccount> accounts = em.createQuery("SELECT ua FROM UserAccount ua", UserAccount.class).getResultList();

            for (UserAccount acc : accounts) {
                LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
                LocalDate lastDay = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());

                Date firstDate = java.sql.Date.valueOf(firstDay);
                Date lastDate = java.sql.Date.valueOf(lastDay);

                List<BigDecimal> balances = em.createNamedQuery("DailyAccountBalance.findByAccNo", BigDecimal.class)
                        .setParameter("accountNumber", acc.getAccountNumber())
                        .setParameter("firstDate", firstDate)
                        .setParameter("lastDate", lastDate)
                        .getResultList();

                if (balances.isEmpty()) continue;

                BigDecimal total = balances.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
                int daysInMonth = LocalDate.now().lengthOfMonth();
                BigDecimal average = total.divide(BigDecimal.valueOf(daysInMonth), 2, BigDecimal.ROUND_HALF_UP);

                BigDecimal interestRate = new BigDecimal("0.025");
                BigDecimal interest = average.multiply(interestRate).setScale(2, BigDecimal.ROUND_HALF_UP);

                acc.setAccountBalance(acc.getAccountBalance().add(interest));
                em.merge(acc);

                TransactionRecord txn = new TransactionRecord();
                txn.setAmount(interest);
                txn.setSourceAccount(acc);
                txn.setDestinationAccount(acc);
                txn.setTimestamp(LocalDateTime.now());
                txn.setStatus("INTEREST");

                em.persist(txn);
            }

        } catch (Exception e) {
            throw new InterestCalculationException("Error during monthly interest calculation", e);
        }
    }
}
