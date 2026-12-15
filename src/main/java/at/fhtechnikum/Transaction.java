package at.fhtechnikum;

import java.time.LocalDateTime;

public abstract class Transaction {
    private String transactionId;

    private LocalDateTime timestamp;

    private double amount;

    // TODO remove when ChargingSession gets its own constructor (C-US4.1)
    protected Transaction() {
    }

    protected Transaction(final String transactionId, final double amount) {
        this.transactionId = transactionId;
        this.timestamp = LocalDateTime.now();
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public abstract String getDescription();

}
