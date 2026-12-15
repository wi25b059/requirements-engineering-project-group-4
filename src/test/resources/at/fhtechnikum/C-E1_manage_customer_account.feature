@C-E1 @Customer
Feature: Manage Customer Account
  As Customer, I want to manage my Customer Account,
  so that I may charge in the EV Charging Network.

  Background:
    Given the following Customers have a Customer Account by Registration:
      | customerId | name             | email                       |
      | C001       | Anna Gruber      | anna.gruber@example.at      |
      | C002       | Lukas Hofer      | lukas.hofer@example.at      |
      | C003       | Sophie Wagner    | sophie.wagner@example.at    |
      | C004       | Maximilian Bauer | maximilian.bauer@example.at |
      | C005       | Elena Novak      | elena.novak@example.at      |

  # ---------------------------------------------------------------
  # C-US1.1 create Customer Account
  # As Customer, I want to create a Customer Account by Registration with my
  # name and e-mail address, so that I am allowed to use the Charging Points.
  # ---------------------------------------------------------------

  @C-US1.1 @MVP
  Scenario: The 5 Customers are registered in the EV Charging Network
    Then the EV Charging Network has 5 registered Customers
    And the Customer "C001" has a Customer Account
    And the Customer "C005" has a Customer Account

  @C-US1.1 @MVP
  Scenario: A new Customer creates a Customer Account by Registration
    When a Customer registers with customer id "C006", name "Jonas Steiner" and email "jonas.steiner@example.at"
    Then the EV Charging Network has 6 registered Customers
    And the Customer Account of "C006" has the name "Jonas Steiner" and the email "jonas.steiner@example.at"
    And the Balance of the Customer Account of "C006" is 0.00 EUR

  # Error case: required data is missing or wrong
  @C-US1.1 @MVP
  Scenario Outline: Registration requires a customer id, a name and a valid email
    When a Customer tries to register with customer id "<customerId>", name "<name>" and email "<email>"
    Then the request is rejected with "<message>"
    And the EV Charging Network has 5 registered Customers

    Examples:
      | customerId | name          | email                    | message                                    |
      |            | Jonas Steiner | jonas.steiner@example.at | customerId is required                     |
      | C006       |               | jonas.steiner@example.at | name is required                           |
      | C006       | Jonas Steiner |                          | email is required                          |
      | C006       | Jonas Steiner | jonas.steiner.example.at | email is invalid: jonas.steiner.example.at |

  # Error case: the customer id is already in use
  @C-US1.1 @MVP
  Scenario: Registration with an existing customer id does not replace the original Customer
    When a Customer tries to register with customer id "C001", name "Jonas Steiner" and email "jonas.steiner@example.at"
    Then the request is rejected with "Customer already exists: C001"
    And the EV Charging Network has 5 registered Customers
    And the Customer Account of "C001" has the name "Anna Gruber" and the email "anna.gruber@example.at"

  # ---------------------------------------------------------------
  # C-US1.2 read Customer Account
  # As Customer, I want to read my Customer Account,
  # so that I can check that my data was stored correctly.
  # ---------------------------------------------------------------

  @C-US1.2 @MVP
  Scenario: Customer reads the own Customer Account
    When the Customer "C003" reads the own Customer Account
    Then the Customer Account shows the following data:
      | customerId | name          | email                    | balance |
      | C003       | Sophie Wagner | sophie.wagner@example.at | 0.00    |

  @C-US1.2 @MVP
  Scenario Outline: Every registered Customer can read the own Customer Account
    When the Customer "<customerId>" reads the own Customer Account
    Then the Customer Account shows the name "<name>" and the email "<email>"

    Examples:
      | customerId | name             | email                       |
      | C001       | Anna Gruber      | anna.gruber@example.at      |
      | C002       | Lukas Hofer      | lukas.hofer@example.at      |
      | C003       | Sophie Wagner    | sophie.wagner@example.at    |
      | C004       | Maximilian Bauer | maximilian.bauer@example.at |
      | C005       | Elena Novak      | elena.novak@example.at      |

  # Error case: without Registration there is no Customer Account
  @C-US1.2 @MVP
  Scenario: A person without Registration has no Customer Account
    When the Customer "C099" reads the own Customer Account
    Then no Customer Account is shown
