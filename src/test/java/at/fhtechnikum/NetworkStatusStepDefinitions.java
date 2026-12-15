package at.fhtechnikum;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class NetworkStatusStepDefinitions {
    private ChargingStationManager stationManager = new ChargingStationManager();
    private String networkStatus;

    @Given("the EV Charging Network with the following Station Pricing:")
    public void networkWithPricing(final DataTable table) {
        for (final Map<String, String> row : table.asMaps()) {
            stationManager.createChargingStation(row.get("stationId"), row.get("stationName"));
            stationManager.setStationPricing(row.get("stationId"), new StationPricing(
                    Double.parseDouble(row.get("energyPriceAC")), Double.parseDouble(row.get("energyPriceDC")),
                    Double.parseDouble(row.get("parkingPriceAC")), Double.parseDouble(row.get("parkingPriceDC"))));
        }
    }

    @Given("the EV Charging Network with the following Operating Status:")
    public void networkWithOperatingStatus(final DataTable table) {
        for (final Map<String, String> row : table.asMaps()) {
            final ChargingPoint point = stationManager.createChargingPoint(row.get("stationId"),
                    row.get("chargingPointId"), ChargingMode.valueOf(row.get("chargingMode")));
            point.setOperatingStatus(OperatingStatus.valueOf(row.get("operatingStatus")));
        }
    }

    @Given("an EV Charging Network without Charging Stations")
    public void emptyNetwork() {
        stationManager = new ChargingStationManager();
    }

    @Given("a new Charging Station {string} with the station name {string} is opened")
    public void newStation(final String stationId, final String stationName) {
        stationManager.createChargingStation(stationId, stationName);
    }

    @Given("the Charging Point {string} of the Charging Station {string} is now {string}")
    public void pointIsNow(final String pointId, final String stationId, final String status) {
        stationManager.getChargingStation(stationId).getChargingPoint(pointId)
                .setOperatingStatus(OperatingStatus.valueOf(status));
    }

    @Given("the Station Pricing of the Charging Station {string} changes to {double} AC and {double} DC per kWh and {double} AC and {double} DC per minute")
    public void pricingChanges(final String stationId, final double energyPriceAC, final double energyPriceDC,
                               final double parkingPriceAC, final double parkingPriceDC) {
        stationManager.setStationPricing(stationId,
                new StationPricing(energyPriceAC, energyPriceDC, parkingPriceAC, parkingPriceDC));
    }

    @When("the Owner reads the Network Status")
    public void ownerReadsNetworkStatus() {
        networkStatus = stationManager.getNetworkStatus();
    }

    @When("the Customer reads the Network Status")
    public void customerReadsNetworkStatus() {
        networkStatus = stationManager.getNetworkStatus();
    }

    @Then("the following Network Status is shown:")
    public void networkStatusIsShown(final String expectedStatus) {
        assertThat(networkStatus).isEqualTo(expectedStatus);
    }

    @Then("the Network Status contains {string}")
    public void networkStatusContains(final String text) {
        assertThat(networkStatus).contains(text);
    }

    @Then("the Network Status does not contain {string}")
    public void networkStatusDoesNotContain(final String text) {
        assertThat(networkStatus).doesNotContain(text);
    }
}
