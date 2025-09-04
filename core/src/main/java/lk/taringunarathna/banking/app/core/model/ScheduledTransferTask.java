package lk.taringunarathna.banking.app.core.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ScheduledTransferTask implements Serializable {
    private int sourceAccountNo;
    private int destinationAccountNo;
    private double amount;
    private String taskId;
    private LocalDateTime executeAt;

    public ScheduledTransferTask(String taskId, int sourceAccountNo, int destinationAccountNo, double amount, LocalDateTime executeAt) {
        this.taskId = taskId;
        this.sourceAccountNo = sourceAccountNo;
        this.destinationAccountNo = destinationAccountNo;
        this.amount = amount;
        this.executeAt = executeAt;
    }

    public int getSourceAccountNo() {
        return sourceAccountNo;
    }

    public void setSourceAccountNo(int sourceAccountNo) {
        this.sourceAccountNo = sourceAccountNo;
    }

    public int getDestinationAccountNo() {
        return destinationAccountNo;
    }

    public void setDestinationAccountNo(int destinationAccountNo) {
        this.destinationAccountNo = destinationAccountNo;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public LocalDateTime getExecuteAt() {
        return executeAt;
    }

    public void setExecuteAt(LocalDateTime executeAt) {
        this.executeAt = executeAt;
    }
}
