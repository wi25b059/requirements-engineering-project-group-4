package at.fhtechnikum;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CustomerManager {
    private final List<Customer> customers = new ArrayList<>();

    public Customer createCustomer(final String customerId, final String name, final String email) {
        final Customer customer = new Customer(customerId, name, email);
        if (getCustomer(customerId) != null) {
            throw new IllegalArgumentException("Customer already exists: " + customerId);
        }
        customers.add(customer);
        return customer;
    }

    public Customer getCustomer(final String customerId) {
        return customers.stream()
                .filter(customer -> customer.getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);
    }

    public List<Customer> getAllCustomers() {
        return List.copyOf(customers);
    }

    public void updateCustomer(final String customerId, final String name, final String email) {
        // TODO
    }

    public void deleteCustomer(final String customerId) {
        // TODO
    }

    public TopUp topUp(final String customerId, final double amount) {
        return requireCustomer(customerId).getCustomerAccount().topUp(amount);
    }

    public double getBalance(final String customerId) {
        return requireCustomer(customerId).getCustomerAccount().getBalance();
    }

    public List<Transaction> getTransactionHistory(final String customerId) {
        // TODO Auto-generated return
        return null;
    }

    public List<Transaction> getTransactionHistory(final String customerId, final LocalDate from, final LocalDate to) {
        // TODO Auto-generated return
        return null;
    }

    private Customer requireCustomer(final String customerId) {
        final Customer customer = getCustomer(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found: " + customerId);
        }
        return customer;
    }

}
