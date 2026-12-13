package at.fhtechnikum;

import java.time.LocalDateTime;

public abstract class Transaction {
    private String transactionId;

    private LocalDateTime timestamp;

    private double amount;

    public double getAmount() {
        // TODO Auto-generated return
        return 0;
    }

    public LocalDateTime getTimestamp() {
        // TODO Auto-generated return
        return null;
    }

    public String getDescription() {
        // TODO Auto-generated return
        return null;
    }

}
