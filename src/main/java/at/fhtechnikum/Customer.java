package at.fhtechnikum;

import static at.fhtechnikum.Utils.requireNonBlank;

public class Customer {
    private final String customerId;

    private String name;

    private String email;

    private final CustomerAccount customerAccount = new CustomerAccount();

    public Customer(final String customerId, final String name, final String email) {
        this.customerId = requireNonBlank(customerId, "customerId");
        this.name = requireNonBlank(name, "name");
        this.email = requireNonBlank(email, "email");
        if (!email.contains("@")) {
            throw new IllegalArgumentException("email is invalid: " + email);
        }
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount getCustomerAccount() {
        return customerAccount;
    }

    public void update(final String name, final String email) {
        // TODO
    }

    @Override
    public String toString() {
        return "Customer{customerId='" + customerId + "', name='" + name + "', email='" + email
                + "', balance=" + customerAccount.getBalance() + "}";
    }

}
