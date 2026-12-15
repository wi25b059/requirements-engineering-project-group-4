package at.fhtechnikum;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CustomerAccount {
    private double balance;

    private final List<Transaction> transactions = new ArrayList<>();

    public double getBalance() {
        return balance;
    }

    public boolean hasBalance() {
        // TODO Auto-generated return
        return false;
    }

    public TopUp topUp(final double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be greater than 0");
        }
        final TopUp topUp = new TopUp("T" + (transactions.size() + 1), amount);
        addTransaction(topUp);
        // round to cents, because double is not exact (0.1 + 0.2 = 0.30000000000000004)
        balance = Math.round((balance + amount) * 100) / 100.0;
        return topUp;
    }

    public void debit(final double amount) {
        // TODO
    }

    public void addTransaction(final Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getTransactionHistory() {
        // TODO Auto-generated return
        return null;
    }

    public List<Transaction> getTransactionHistory(final LocalDate from, final LocalDate to) {
        // TODO Auto-generated return
        return null;
    }

}
