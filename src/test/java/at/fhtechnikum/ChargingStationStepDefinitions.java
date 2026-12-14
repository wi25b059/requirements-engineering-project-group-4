package at.fhtechnikum;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.tuple;

public class ChargingStationStepDefinitions {
    private final ChargingStationManager stationManager = new ChargingStationManager();
    private List<ChargingStation> stationList;
    private ChargingStation selectedStation;
    private Throwable creationFailure;

    @Given("the EV Charging Network has the following Charging Stations:")
    public void theNetworkHasStations(final DataTable table) {
        for (final Map<String, String> row : table.asMaps(String.class, String.class)) {
            stationManager.createChargingStation(row.get("stationId"), row.get("stationName"));
        }
    }

    @When("the Owner creates a Charging Station with station id {string} and station name {string}")
    public void createStation(final String stationId, final String stationName) {
        final ChargingStation station = stationManager.createChargingStation(stationId, stationName);
        assertThat(station.getStationId()).isEqualTo(stationId);
        assertThat(station.getStationName()).isEqualTo(stationName);
        assertThat(stationManager.getChargingStation(stationId)).isSameAs(station);
    }

    @Then("the EV Charging Network has {int} Charging Stations")
    public void stationCountIs(final int expectedCount) {
        assertThat(stationManager.getAllChargingStations()).hasSize(expectedCount);
    }

    @Then("the Charging Station {string} has the station name {string}")
    public void stationHasName(final String stationId, final String stationName) {
        final ChargingStation station = stationManager.getChargingStation(stationId);
        assertThat(station).isNotNull();
        assertThat(station.getStationId()).isEqualTo(stationId);
        assertThat(station.getStationName()).isEqualTo(stationName);
    }

    @Then("the Charging Station {string} has {int} Charging Points")
    public void stationHasPointCount(final String stationId, final int expectedCount) {
        final ChargingStation station = stationManager.getChargingStation(stationId);
        assertThat(station).isNotNull();
        assertThat(station.getChargingPoints()).hasSize(expectedCount);
    }

    @When("the Owner reads the list of all Charging Stations")
    public void readStations() {
        stationList = stationManager.getAllChargingStations();
    }

    @Then("the list contains the following Charging Stations:")
    public void stationListContains(final DataTable table) {
        assertThat(stationList)
                .extracting(ChargingStation::getStationId, ChargingStation::getStationName)
                .containsExactlyInAnyOrderElementsOf(table.asMaps(String.class, String.class).stream()
                        .map(row -> tuple(row.get("stationId"), row.get("stationName")))
                        .toList());
    }

    @When("the Owner reads the Charging Station {string}")
    public void readStation(final String stationId) {
        selectedStation = stationManager.getChargingStation(stationId);
        assertThat(selectedStation).isNotNull();
        assertThat(selectedStation.getStationId()).isEqualTo(stationId);
    }

    @Then("the station name is {string}")
    public void selectedStationHasName(final String stationName) {
        assertThat(selectedStation).isNotNull();
        assertThat(selectedStation.getStationName()).isEqualTo(stationName);
    }

    @When("the Owner tries to create a Charging Station with station id {string} and station name {string}")
    public void tryCreateStation(final String stationId, final String stationName) {
        creationFailure = catchThrowable(() -> stationManager.createChargingStation(stationId, stationName));
    }

    @When("the Owner tries to create a Charging Station without a station id")
    public void tryCreateStationWithoutId() {
        tryCreateStation(null, "Test Station");
    }

    @When("the Owner tries to create a Charging Station without a station name")
    public void tryCreateStationWithoutName() {
        tryCreateStation("CS11", null);
    }

    @Then("station creation is rejected because the station id is required")
    public void creationIsRejectedForMissingId() {
        assertThat(creationFailure)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("stationId is required");
    }

    @Then("station creation is rejected because the station name is required")
    public void creationIsRejectedForMissingName() {
        assertThat(creationFailure)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("stationName is required");
    }

    @Then("station creation is rejected because station id {string} is already in use")
    public void creationIsRejectedForDuplicateId(final String stationId) {
        assertThat(creationFailure)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Station already exists: " + stationId);
    }
}
