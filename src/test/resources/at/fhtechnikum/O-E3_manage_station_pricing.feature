@O-E3 @Owner
Feature: Manage Station Pricing
  As Owner, I want to manage the Station Pricing of each Charging Station,
  so that every site can be billed at its own rates.

  Background:
    Given the following Charging Stations without Station Pricing:
      | stationId | stationName       |
      | CS01      | Wien Hauptbahnhof |
      | CS02      | Wien Praterstern  |
      | CS03      | Graz Murpark      |

  # ---------------------------------------------------------------
  # O-US3.1 set Station Pricing
  # As Owner, I want to set the Station Pricing of a Charging Station
  # (Energy Price and Parking Price for AC and DC) at any time, so that
  # new Charging Sessions are billed with the current prices while
  # running ones keep the prices from their start.
  # ---------------------------------------------------------------

  @O-US3.1 @MVP
  Scenario: Owner sets the Station Pricing of a Charging Station
    When the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS01      | 0.45          | 0.65          | 0.05           | 0.10           |
    Then the Charging Station "CS01" has the Energy Price 0.45 and the Parking Price 0.05 for "AC"
    And the Charging Station "CS01" has the Energy Price 0.65 and the Parking Price 0.10 for "DC"

  @O-US3.1 @MVP
  Scenario: Different Charging Stations have different prices at the same time
    When the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS01      | 0.45          | 0.65          | 0.05           | 0.10           |
      | CS02      | 0.39          | 0.59          | 0.02           | 0.08           |
    Then the Charging Station "CS01" has the Energy Price 0.45 and the Parking Price 0.05 for "AC"
    And the Charging Station "CS02" has the Energy Price 0.39 and the Parking Price 0.02 for "AC"

  @O-US3.1 @MVP
  Scenario: Owner changes the Station Pricing of a Charging Station
    Given the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS01      | 0.45          | 0.65          | 0.05           | 0.10           |
    When the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS01      | 0.50          | 0.70          | 0.06           | 0.12           |
    Then the Charging Station "CS01" has the Energy Price 0.50 and the Parking Price 0.06 for "AC"
    And the Charging Station "CS01" has the Energy Price 0.70 and the Parking Price 0.12 for "DC"

  # Edge case: free of charge is allowed
  @O-US3.1 @MVP
  Scenario: Owner offers free parking
    When the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS03      | 0.45          | 0.65          | 0.00           | 0.00           |
    Then the Charging Station "CS03" has the Energy Price 0.45 and the Parking Price 0.00 for "AC"
    And the Charging Station "CS03" has the Energy Price 0.65 and the Parking Price 0.00 for "DC"

  # Error case: a negative price is rejected and the old prices stay valid
  @O-US3.1 @MVP
  Scenario Outline: Owner cannot set a negative price
    Given the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS01      | 0.45          | 0.65          | 0.05           | 0.10           |
    When the Owner tries to set the following Station Pricing:
      | stationId | energyPriceAC   | energyPriceDC   | parkingPriceAC   | parkingPriceDC   |
      | CS01      | <energyPriceAC> | <energyPriceDC> | <parkingPriceAC> | <parkingPriceDC> |
    Then the Station Pricing is rejected with "prices must not be negative"
    And the Charging Station "CS01" has the Energy Price 0.45 and the Parking Price 0.05 for "AC"
    And the Charging Station "CS01" has the Energy Price 0.65 and the Parking Price 0.10 for "DC"

    Examples:
      | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | -0.01         | 0.70          | 0.06           | 0.12           |
      | 0.50          | -0.01         | 0.06           | 0.12           |
      | 0.50          | 0.70          | -0.01          | 0.12           |
      | 0.50          | 0.70          | 0.06           | -0.01          |

  # Error case: unknown Charging Station
  @O-US3.1 @MVP
  Scenario: Owner cannot set the Station Pricing of an unknown Charging Station
    When the Owner tries to set the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS99      | 0.45          | 0.65          | 0.05           | 0.10           |
    Then the Station Pricing is rejected with "Station not found: CS99"

  # ---------------------------------------------------------------
  # O-US3.2 read Station Pricing
  # As Owner, I want to read the Station Pricing of a Charging Station,
  # so that I can verify what Customers currently pay there.
  # ---------------------------------------------------------------

  @O-US3.2 @MVP
  Scenario: Owner reads the Station Pricing of a Charging Station
    Given the Owner sets the following Station Pricing:
      | stationId | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS02      | 0.39          | 0.59          | 0.02           | 0.08           |
    When the Owner reads the Station Pricing of the Charging Station "CS02"
    Then the following Station Pricing is shown:
      | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | 0.39          | 0.59          | 0.02           | 0.08           |

  # Edge case: no prices were set yet
  @O-US3.2 @MVP
  Scenario: Owner reads a Charging Station without Station Pricing
    When the Owner reads the Station Pricing of the Charging Station "CS03"
    Then no Station Pricing is shown

  # Error case: unknown Charging Station
  @O-US3.2 @MVP
  Scenario: Owner cannot read the Station Pricing of an unknown Charging Station
    When the Owner tries to read the Station Pricing of the Charging Station "CS99"
    Then the Station Pricing is rejected with "Station not found: CS99"
