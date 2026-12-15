@C-E3 @Customer
Feature: View Network Status as Customer
  As Customer, I want to view the Network Status,
  so that I do not drive to an occupied or expensive Charging Station.

  Background:
    Given the EV Charging Network with the following Station Pricing:
      | stationId | stationName       | energyPriceAC | energyPriceDC | parkingPriceAC | parkingPriceDC |
      | CS01      | Wien Hauptbahnhof | 0.45          | 0.65          | 0.05           | 0.10           |
      | CS02      | Wien Praterstern  | 0.39          | 0.59          | 0.02           | 0.08           |
    And the EV Charging Network with the following Operating Status:
      | stationId | chargingPointId | chargingMode | operatingStatus |
      | CS01      | CS01-CP1        | AC           | AVAILABLE       |
      | CS01      | CS01-CP2        | DC           | OCCUPIED        |
      | CS02      | CS02-CP1        | AC           | OUT_OF_ORDER    |
      | CS02      | CS02-CP2        | DC           | AVAILABLE       |

  # ---------------------------------------------------------------
  # C-US3.1 read Network Status
  # As Customer, I want to read the Network Status with Station Pricing and
  # the Operating Status of each Charging Point, so that I can decide where
  # to charge.
  # ---------------------------------------------------------------

  @C-US3.1 @MVP
  Scenario: Customer reads the Network Status to decide where to charge
    When the Customer reads the Network Status
    Then the following Network Status is shown:
      """
      Network Status:
      CS01 Wien Hauptbahnhof
        AC: 0.45 EUR/kWh, 0.05 EUR/min | DC: 0.65 EUR/kWh, 0.10 EUR/min
        CS01-CP1 (AC): available
        CS01-CP2 (DC): occupied
      CS02 Wien Praterstern
        AC: 0.39 EUR/kWh, 0.02 EUR/min | DC: 0.59 EUR/kWh, 0.08 EUR/min
        CS02-CP1 (AC): out of order
        CS02-CP2 (DC): available
      """

  @C-US3.1 @MVP
  Scenario: Customer sees the new prices after a price change
    Given the Station Pricing of the Charging Station "CS02" changes to 0.49 AC and 0.69 DC per kWh and 0.03 AC and 0.09 DC per minute
    When the Customer reads the Network Status
    Then the Network Status contains "AC: 0.49 EUR/kWh, 0.03 EUR/min | DC: 0.69 EUR/kWh, 0.09 EUR/min"
    And the Network Status does not contain "AC: 0.39 EUR/kWh"

  # Edge case: the Operating Status changed since the last reading
  @C-US3.1 @MVP
  Scenario: Customer sees that an occupied Charging Point is available again
    Given the Charging Point "CS01-CP2" of the Charging Station "CS01" is now "AVAILABLE"
    When the Customer reads the Network Status
    Then the Network Status contains "CS01-CP2 (DC): available"
    And the Network Status does not contain "occupied"

  # Edge case: nothing is available
  @C-US3.1 @MVP
  Scenario: Customer sees that no Charging Point is available
    Given the Charging Point "CS01-CP1" of the Charging Station "CS01" is now "OCCUPIED"
    And the Charging Point "CS02-CP2" of the Charging Station "CS02" is now "OUT_OF_ORDER"
    When the Customer reads the Network Status
    Then the Network Status does not contain "available"
