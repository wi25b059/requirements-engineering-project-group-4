package at.fhtechnikum;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CustomerManager {
    public List<Customer> customers = new ArrayList<>();

    public Customer createCustomer(final String customerId, final String name, final String email) {
        // TODO Auto-generated return
        return null;
    }

    public Customer getCustomer(final String customerId) {
        // TODO Auto-generated return
        return null;
    }

    public List<Customer> getAllCustomers() {
        // TODO Auto-generated return
        return null;
    }

    public void updateCustomer(final String customerId, final String name, final String email) {
        // TODO
    }

    public void deleteCustomer(final String customerId) {
        // TODO
    }

    public TopUp topUp(final String customerId, final double amount) {
        // TODO Auto-generated return
        return null;
    }

    public double getBalance(final String customerId) {
        // TODO Auto-generated return
        return 0;
    }

    public List<Transaction> getTransactionHistory(final String customerId) {
        // TODO Auto-generated return
        return null;
    }

    public List<Transaction> getTransactionHistory(final String customerId, final LocalDate from, final LocalDate to) {
        // TODO Auto-generated return
        return null;
    }

}
