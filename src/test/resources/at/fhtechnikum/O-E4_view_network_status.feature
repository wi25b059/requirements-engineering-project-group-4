@O-E4 @Owner
Feature: View Network Status as Owner
  As Owner, I want to view the Network Status,
  so that I know what is going on in my EV Charging Network right now.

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
  # O-US4.1 read Network Status
  # As Owner, I want to read the Network Status with Station Pricing and
  # the Operating Status of all Charging Points per Charging Station,
  # so that I notice problems and wrong prices immediately.
  # ---------------------------------------------------------------

  @O-US4.1 @MVP
  Scenario: Owner reads the Network Status of all Charging Stations
    When the Owner reads the Network Status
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

  @O-US4.1 @MVP
  Scenario: Owner notices a Charging Point that just broke
    Given the Charging Point "CS01-CP1" of the Charging Station "CS01" is now "OUT_OF_ORDER"
    When the Owner reads the Network Status
    Then the Network Status contains "CS01-CP1 (AC): out of order"
    And the Network Status does not contain "CS01-CP1 (AC): available"

  # Edge case: new Charging Station without Station Pricing and without Charging Points
  @O-US4.1 @MVP
  Scenario: Owner notices a Charging Station without Station Pricing
    Given a new Charging Station "CS03" with the station name "Graz Murpark" is opened
    When the Owner reads the Network Status
    Then the Network Status contains "CS03 Graz Murpark"
    And the Network Status contains "no Station Pricing"

  # Edge case: the EV Charging Network is still empty
  @O-US4.1 @MVP
  Scenario: Owner reads the Network Status of an empty EV Charging Network
    Given an EV Charging Network without Charging Stations
    When the Owner reads the Network Status
    Then the following Network Status is shown:
      """
      Network Status:
        no Charging Stations
      """
