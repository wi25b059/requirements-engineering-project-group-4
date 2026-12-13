package at.fhtechnikum;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CustomerAccount {
    private double balance;

    public List<Transaction> transactions = new ArrayList<>();

    public double getBalance() {
        // TODO Auto-generated return
        return 0;
    }

    public boolean hasBalance() {
        // TODO Auto-generated return
        return false;
    }

    public TopUp topUp(final double amount) {
        // TODO Auto-generated return
        return null;
    }

    public void debit(final double amount) {
        // TODO
    }

    public void addTransaction(final Transaction transaction) {
        // TODO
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
