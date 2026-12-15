package at.fhtechnikum;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

public class StationPricingStepDefinitions {
    private final ChargingStationManager stationManager = new ChargingStationManager();
    private StationPricing shownPricing;
    private Throwable pricingFailure;

    @Given("the following Charging Stations without Station Pricing:")
    public void stationsWithoutPricing(final DataTable table) {
        for (final Map<String, String> row : table.asMaps()) {
            stationManager.createChargingStation(row.get("stationId"), row.get("stationName"));
        }
    }

    @When("the Owner sets the following Station Pricing:")
    public void setPricing(final DataTable table) {
        for (final Map<String, String> row : table.asMaps()) {
            stationManager.setStationPricing(row.get("stationId"), new StationPricing(
                    Double.parseDouble(row.get("energyPriceAC")), Double.parseDouble(row.get("energyPriceDC")),
                    Double.parseDouble(row.get("parkingPriceAC")), Double.parseDouble(row.get("parkingPriceDC"))));
        }
    }

    @When("the Owner tries to set the following Station Pricing:")
    public void trySetPricing(final DataTable table) {
        pricingFailure = catchThrowable(() -> setPricing(table));
    }

    @When("the Owner reads the Station Pricing of the Charging Station {string}")
    public void readPricing(final String stationId) {
        shownPricing = stationManager.getStationPricing(stationId);
    }

    @When("the Owner tries to read the Station Pricing of the Charging Station {string}")
    public void tryReadPricing(final String stationId) {
        pricingFailure = catchThrowable(() -> stationManager.getStationPricing(stationId));
    }

    @Then("the Charging Station {string} has the Energy Price {double} and the Parking Price {double} for {string}")
    public void stationHasPrices(final String stationId, final double energyPrice, final double parkingPrice,
                                 final String mode) {
        final StationPricing pricing = stationManager.getStationPricing(stationId);
        assertThat(pricing.getEnergyPrice(ChargingMode.valueOf(mode))).isEqualTo(energyPrice);
        assertThat(pricing.getParkingPrice(ChargingMode.valueOf(mode))).isEqualTo(parkingPrice);
    }

    @Then("the following Station Pricing is shown:")
    public void pricingIsShown(final DataTable table) {
        final Map<String, String> row = table.asMaps().get(0);
        assertThat(shownPricing.getEnergyPrice(ChargingMode.AC)).isEqualTo(Double.parseDouble(row.get("energyPriceAC")));
        assertThat(shownPricing.getEnergyPrice(ChargingMode.DC)).isEqualTo(Double.parseDouble(row.get("energyPriceDC")));
        assertThat(shownPricing.getParkingPrice(ChargingMode.AC)).isEqualTo(Double.parseDouble(row.get("parkingPriceAC")));
        assertThat(shownPricing.getParkingPrice(ChargingMode.DC)).isEqualTo(Double.parseDouble(row.get("parkingPriceDC")));
    }

    @Then("no Station Pricing is shown")
    public void noPricingIsShown() {
        assertThat(shownPricing).isNull();
    }

    @Then("the Station Pricing is rejected with {string}")
    public void pricingIsRejected(final String message) {
        assertThat(pricingFailure).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }
}
