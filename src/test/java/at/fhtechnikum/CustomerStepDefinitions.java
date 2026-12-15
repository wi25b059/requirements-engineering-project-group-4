package at.fhtechnikum;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

public class CustomerStepDefinitions {
    private final CustomerManager customerManager = new CustomerManager();
    private Customer shownCustomer;
    private double shownBalance;
    private Throwable failure;

    // ---------------- C-E1 Customer Account ----------------

    @Given("the following Customers have a Customer Account by Registration:")
    public void customersAreRegistered(final DataTable table) {
        for (final Map<String, String> row : table.asMaps()) {
            customerManager.createCustomer(row.get("customerId"), row.get("name"), row.get("email"));
        }
    }

    @When("a Customer registers with customer id {string}, name {string} and email {string}")
    public void register(final String customerId, final String name, final String email) {
        customerManager.createCustomer(customerId, name, email);
    }

    @When("a Customer tries to register with customer id {string}, name {string} and email {string}")
    public void tryRegister(final String customerId, final String name, final String email) {
        failure = catchThrowable(() -> customerManager.createCustomer(customerId, name, email));
    }

    @When("the Customer {string} reads the own Customer Account")
    public void readCustomerAccount(final String customerId) {
        shownCustomer = customerManager.getCustomer(customerId);
    }

    @Then("the EV Charging Network has {int} registered Customers")
    public void customerCountIs(final int expectedCount) {
        assertThat(customerManager.getAllCustomers()).hasSize(expectedCount);
    }

    @Then("the Customer {string} has a Customer Account")
    public void customerHasAccount(final String customerId) {
        assertThat(customerManager.getCustomer(customerId).getCustomerAccount()).isNotNull();
    }

    @Then("the Customer Account of {string} has the name {string} and the email {string}")
    public void accountHasData(final String customerId, final String name, final String email) {
        final Customer customer = customerManager.getCustomer(customerId);
        assertThat(customer.getName()).isEqualTo(name);
        assertThat(customer.getEmail()).isEqualTo(email);
    }

    @Then("the Customer Account shows the following data:")
    public void accountShowsData(final DataTable table) {
        final Map<String, String> row = table.asMaps().get(0);
        assertThat(shownCustomer.getCustomerId()).isEqualTo(row.get("customerId"));
        assertThat(shownCustomer.getName()).isEqualTo(row.get("name"));
        assertThat(shownCustomer.getEmail()).isEqualTo(row.get("email"));
        assertThat(shownCustomer.getCustomerAccount().getBalance()).isEqualTo(Double.parseDouble(row.get("balance")));
    }

    @Then("the Customer Account shows the name {string} and the email {string}")
    public void accountShowsNameAndEmail(final String name, final String email) {
        assertThat(shownCustomer.getName()).isEqualTo(name);
        assertThat(shownCustomer.getEmail()).isEqualTo(email);
    }

    @Then("no Customer Account is shown")
    public void noAccountIsShown() {
        assertThat(shownCustomer).isNull();
    }

    // ---------------- C-E2 Top-Ups ----------------

    @When("the Customer {string} tops up the Customer Account with {double} EUR")
    public void topUp(final String customerId, final double amount) {
        final TopUp topUp = customerManager.topUp(customerId, amount);
        assertThat(topUp.getAmount()).isEqualTo(amount);
    }

    @When("the Customer {string} tries to top up the Customer Account with {double} EUR")
    public void tryTopUp(final String customerId, final double amount) {
        failure = catchThrowable(() -> customerManager.topUp(customerId, amount));
    }

    @When("the Customer {string} reads the Balance")
    public void readBalance(final String customerId) {
        shownBalance = customerManager.getBalance(customerId);
    }

    @When("the Customer {string} tries to read the Balance")
    public void tryReadBalance(final String customerId) {
        failure = catchThrowable(() -> customerManager.getBalance(customerId));
    }

    @Then("the shown Balance is {double} EUR")
    public void shownBalanceIs(final double balance) {
        assertThat(shownBalance).isEqualTo(balance);
    }

    @Then("the Balance of the Customer Account of {string} is {double} EUR")
    public void balanceIs(final String customerId, final double balance) {
        assertThat(customerManager.getBalance(customerId)).isEqualTo(balance);
    }

    @Then("the request is rejected with {string}")
    public void requestIsRejected(final String message) {
        assertThat(failure).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }
}
