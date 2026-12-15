@C-E2 @Customer
Feature: Manage Top-Ups
  As Customer, I want to manage Top-Ups of my Customer Account,
  so that I fulfil the Prepaid System.

  Background:
    Given the following Customers have a Customer Account by Registration:
      | customerId | name          | email                    |
      | C001       | Anna Gruber   | anna.gruber@example.at   |
      | C002       | Lukas Hofer   | lukas.hofer@example.at   |
      | C003       | Sophie Wagner | sophie.wagner@example.at |

  # ---------------------------------------------------------------
  # C-US2.1 Top-Up Customer Account
  # As Customer, I want to top up my Customer Account with an amount of my
  # choice, so that my Balance covers the next Charging Session before I
  # plug in.
  # ---------------------------------------------------------------

  @C-US2.1 @MVP
  Scenario Outline: Customer tops up the Customer Account with an amount of choice
    When the Customer "C001" tops up the Customer Account with <amount> EUR
    Then the Balance of the Customer Account of "C001" is <amount> EUR

    Examples:
      | amount |
      | 0.01   |
      | 25.50  |
      | 100.00 |

  @C-US2.1 @MVP
  Scenario: Several Top-Ups are added to the Balance
    When the Customer "C001" tops up the Customer Account with 50.00 EUR
    And the Customer "C001" tops up the Customer Account with 25.50 EUR
    Then the Balance of the Customer Account of "C001" is 75.50 EUR

  @C-US2.1 @MVP
  Scenario: A Top-Up only changes the Balance of the own Customer Account
    When the Customer "C001" tops up the Customer Account with 50.00 EUR
    Then the Balance of the Customer Account of "C001" is 50.00 EUR
    And the Balance of the Customer Account of "C002" is 0.00 EUR

  # Edge case: cents must be added exactly
  @C-US2.1 @MVP
  Scenario: Small Top-Ups are added exactly to the cent
    When the Customer "C001" tops up the Customer Account with 0.10 EUR
    And the Customer "C001" tops up the Customer Account with 0.20 EUR
    Then the Balance of the Customer Account of "C001" is 0.30 EUR

  # Error case: only a positive amount is allowed
  @C-US2.1 @MVP
  Scenario Outline: Customer cannot top up with zero or a negative amount
    Given the Customer "C001" tops up the Customer Account with 20.00 EUR
    When the Customer "C001" tries to top up the Customer Account with <amount> EUR
    Then the request is rejected with "amount must be greater than 0"
    And the Balance of the Customer Account of "C001" is 20.00 EUR

    Examples:
      | amount |
      | 0.00   |
      | -10.00 |

  # Error case: no Top-Up without Registration
  @C-US2.1 @MVP
  Scenario: A person without Registration cannot top up
    When the Customer "C099" tries to top up the Customer Account with 50.00 EUR
    Then the request is rejected with "Customer not found: C099"

  # ---------------------------------------------------------------
  # C-US2.2 read Customer Balance
  # As Customer, I want to read the Balance of my Customer Account, so that
  # I know whether it is enough for the next Charging Session.
  # ---------------------------------------------------------------

  @C-US2.2 @MVP
  Scenario: Customer reads the Balance after a Top-Up
    Given the Customer "C002" tops up the Customer Account with 30.00 EUR
    When the Customer "C002" reads the Balance
    Then the shown Balance is 30.00 EUR

  # Edge case: new Customer without any Top-Up
  @C-US2.2 @MVP
  Scenario: Customer reads the Balance before the first Top-Up
    When the Customer "C003" reads the Balance
    Then the shown Balance is 0.00 EUR

  # Error case: no Balance without Registration
  @C-US2.2 @MVP
  Scenario: A person without Registration cannot read a Balance
    When the Customer "C099" tries to read the Balance
    Then the request is rejected with "Customer not found: C099"
