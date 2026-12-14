@O-E2 @Owner
Feature: Manage Charging Points
  As Owner, I want to manage the Charging Points of a Charging Station,
  so that Customers have something to charge at.

  Background:
    Given the following Charging Stations are available:
      | stationId | stationName              |
      | CS01      | Wien Hauptbahnhof        |
      | CS02      | Wien Praterstern         |
      | CS03      | Graz Murpark             |
      | CS04      | Linz Hafen               |
      | CS05      | Salzburg Messe           |
      | CS06      | Innsbruck Olympiapark    |
      | CS07      | Klagenfurt Lakeside Park |
      | CS08      | St. Poelten Landhaus     |
      | CS09      | Wiener Neustadt Sued     |
      | CS10      | Eisenstadt Zentrum       |
    And the Charging Stations have the following Charging Points:
      | stationId | chargingPointId | chargingMode |
      | CS01      | CS01-CP1        | AC           |
      | CS01      | CS01-CP2        | AC           |
      | CS01      | CS01-CP3        | DC           |
      | CS01      | CS01-CP4        | DC           |
      | CS01      | CS01-CP5        | DC           |
      | CS02      | CS02-CP1        | AC           |
      | CS02      | CS02-CP2        | DC           |
      | CS03      | CS03-CP1        | AC           |
      | CS03      | CS03-CP2        | AC           |
      | CS03      | CS03-CP3        | DC           |
      | CS04      | CS04-CP1        | AC           |
      | CS04      | CS04-CP2        | AC           |
      | CS04      | CS04-CP3        | DC           |
      | CS04      | CS04-CP4        | DC           |
      | CS05      | CS05-CP1        | AC           |
      | CS05      | CS05-CP2        | DC           |
      | CS06      | CS06-CP1        | AC           |
      | CS06      | CS06-CP2        | AC           |
      | CS06      | CS06-CP3        | AC           |
      | CS07      | CS07-CP1        | DC           |
      | CS07      | CS07-CP2        | DC           |
      | CS08      | CS08-CP1        | AC           |
      | CS08      | CS08-CP2        | AC           |
      | CS08      | CS08-CP3        | DC           |
      | CS08      | CS08-CP4        | DC           |
      | CS09      | CS09-CP1        | AC           |
      | CS09      | CS09-CP2        | DC           |
      | CS09      | CS09-CP3        | DC           |
      | CS10      | CS10-CP1        | AC           |
      | CS10      | CS10-CP2        | AC           |

  # ---------------------------------------------------------------
  # O-US2.1 create Charging Point
  # As Owner, I want to create an AC or DC Charging Point at a Charging Station,
  # so that the station can serve Electric Vehicles.
  # ---------------------------------------------------------------

  @O-US2.1 @MVP
  Scenario: Owner creates a DC Charging Point at a Charging Station
    When the Owner creates the Charging Point "CS02-CP3" with Charging Mode "DC" at the Charging Station "CS02"
    Then the Charging Station "CS02" contains 3 Charging Points
    And the Charging Point "CS02-CP3" at the Charging Station "CS02" has the Charging Mode "DC"
    And the Charging Point "CS02-CP3" at the Charging Station "CS02" has the Operating Status "available"

  @O-US2.1 @MVP
  Scenario Outline: Owner creates AC and DC Charging Points at different Charging Stations
    When the Owner creates the Charging Point "<chargingPointId>" with Charging Mode "<chargingMode>" at the Charging Station "<stationId>"
    Then the Charging Station "<stationId>" contains <numberOfChargingPoints> Charging Points
    And the Charging Point "<chargingPointId>" at the Charging Station "<stationId>" has the Charging Mode "<chargingMode>"

    Examples:
      | stationId | chargingPointId | chargingMode | numberOfChargingPoints |
      | CS05      | CS05-CP3        | AC           | 3                      |
      | CS07      | CS07-CP3        | AC           | 3                      |
      | CS10      | CS10-CP3        | DC           | 3                      |

  @O-US2.1 @MVP
  Scenario Outline: Charging Point construction requires an id, mode and station
    When a Charging Point is constructed without "<requiredField>"
    Then Charging Point creation is rejected with "<requiredField> is required"
    And the Charging Station "CS02" contains 2 Charging Points

    Examples:
      | requiredField   |
      | chargingPointId |
      | chargingMode    |
      | chargingStation |

  @O-US2.1 @MVP
  Scenario Outline: Charging Point creation requires a nonblank id
    When the Owner tries to create the Charging Point <chargingPointId> with Charging Mode "AC" at the Charging Station "CS02"
    Then Charging Point creation is rejected with "chargingPointId is required"
    And the Charging Station "CS02" contains 2 Charging Points

    Examples:
      | chargingPointId |
      | ""              |
      | "   "           |

  @O-US2.1 @MVP
  Scenario: Charging Points can only be created at an existing station
    When the Owner tries to create the Charging Point "CS11-CP1" with Charging Mode "AC" at the Charging Station "CS11"
    Then Charging Point creation is rejected with "Station not found: CS11"
    And there are 10 Charging Stations available

  @O-US2.1 @MVP
  Scenario: Creating a duplicate Charging Point does not replace the original
    When the Owner tries to create the Charging Point "CS02-CP1" with Charging Mode "DC" at the Charging Station "CS02"
    Then Charging Point creation is rejected with "Charging point already exists: CS02-CP1"
    And the Charging Station "CS02" contains 2 Charging Points
    And the Charging Point "CS02-CP1" at the Charging Station "CS02" has the Charging Mode "AC"

  @O-US2.1 @MVP
  Scenario: A Charging Point cannot be detached or shared with another station
    When the Owner creates the Charging Point "CS02-CP3" with Charging Mode "AC" at the Charging Station "CS02"
    Then the Charging Point "CS02-CP3" remains attached only to the Charging Station "CS02"

  # ---------------------------------------------------------------
  # O-US2.2 read Charging Points
  # As Owner, I want to read the Charging Points of a Charging Station with
  # Charging Mode and Operating Status, so that I can check that each station
  # has its 2 to 5 Charging Points.
  # ---------------------------------------------------------------

  @O-US2.2 @MVP
  Scenario: Owner reads the Charging Points of a Charging Station
    When the Owner reads the Charging Points of the Charging Station "CS01"
    Then the following Charging Points are shown:
      | chargingPointId | chargingMode | operatingStatus |
      | CS01-CP1        | AC           | available       |
      | CS01-CP2        | AC           | available       |
      | CS01-CP3        | DC           | available       |
      | CS01-CP4        | DC           | available       |
      | CS01-CP5        | DC           | available       |

  @O-US2.2 @MVP
  Scenario Outline: Every Charging Station has between 2 and 5 Charging Points
    When the Owner reads the Charging Points of the Charging Station "<stationId>"
    Then <numberOfChargingPoints> Charging Points are shown
    And <numberOfAC> of them have the Charging Mode "AC"
    And <numberOfDC> of them have the Charging Mode "DC"

    Examples:
      | stationId | numberOfChargingPoints | numberOfAC | numberOfDC |
      | CS01      | 5                      | 2          | 3          |
      | CS02      | 2                      | 1          | 1          |
      | CS03      | 3                      | 2          | 1          |
      | CS04      | 4                      | 2          | 2          |
      | CS05      | 2                      | 1          | 1          |
      | CS06      | 3                      | 3          | 0          |
      | CS07      | 2                      | 0          | 2          |
      | CS08      | 4                      | 2          | 2          |
      | CS09      | 3                      | 1          | 2          |
      | CS10      | 2                      | 2          | 0          |
