@O-E1 @Owner
Feature: Manage Charging Stations
  As Owner, I want to manage Charging Stations,
  so that the system knows all sites of my EV Charging Network.

  Background:
    Given the EV Charging Network has the following Charging Stations:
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

  # ---------------------------------------------------------------
  # O-US1.1 create Charging Station
  # As Owner, I want to create a Charging Station with its station name,
  # so that a newly opened site can go live.
  # ---------------------------------------------------------------

  @O-US1.1 @MVP
  Scenario: Owner sets up the 10 Charging Stations of the EV Charging Network
    Then the EV Charging Network has 10 Charging Stations
    And the Charging Station "CS01" has the station name "Wien Hauptbahnhof"
    And the Charging Station "CS10" has the station name "Eisenstadt Zentrum"

  @O-US1.1 @MVP
  Scenario: Owner creates a newly opened Charging Station
    When the Owner creates a Charging Station with station id "CS11" and station name "Bregenz Seebuehne"
    Then the EV Charging Network has 11 Charging Stations
    And the Charging Station "CS11" has the station name "Bregenz Seebuehne"
    And the Charging Station "CS11" has 0 Charging Points

  @O-US1.1 @MVP
  Scenario Outline: Station creation requires a nonblank id and name
    When the Owner tries to create a Charging Station with station id "<stationId>" and station name "<stationName>"
    Then station creation is rejected because the station <requiredField> is required
    And the EV Charging Network has 10 Charging Stations

    Examples:
      | stationId | stationName  | requiredField |
      |           | Test Station | id            |
      |           |              | id            |
      | CS11      |              | name          |

  @O-US1.1 @MVP
  Scenario: Owner cannot create a station without an id
    When the Owner tries to create a Charging Station without a station id
    Then station creation is rejected because the station id is required
    And the EV Charging Network has 10 Charging Stations

  @O-US1.1 @MVP
  Scenario: Owner cannot create a station without a name
    When the Owner tries to create a Charging Station without a station name
    Then station creation is rejected because the station name is required
    And the EV Charging Network has 10 Charging Stations

  @O-US1.1 @MVP
  Scenario: Creating a station with an existing id does not replace the original station
    When the Owner tries to create a Charging Station with station id "CS01" and station name "Replacement Station"
    Then station creation is rejected because station id "CS01" is already in use
    And the EV Charging Network has 10 Charging Stations
    And the Charging Station "CS01" has the station name "Wien Hauptbahnhof"

  # ---------------------------------------------------------------
  # O-US1.2 read Charging Stations
  # As Owner, I want to read the list of all Charging Stations,
  # so that I see at a glance how big my EV Charging Network is.
  # ---------------------------------------------------------------

  @O-US1.2 @MVP
  Scenario: Owner reads the list of all Charging Stations
    When the Owner reads the list of all Charging Stations
    Then the list contains the following Charging Stations:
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

  @O-US1.2 @MVP
  Scenario Outline: Owner reads a single Charging Station by its station id
    When the Owner reads the Charging Station "<stationId>"
    Then the station name is "<stationName>"

    Examples:
      | stationId | stationName           |
      | CS03      | Graz Murpark          |
      | CS06      | Innsbruck Olympiapark |
      | CS09      | Wiener Neustadt Sued  |
