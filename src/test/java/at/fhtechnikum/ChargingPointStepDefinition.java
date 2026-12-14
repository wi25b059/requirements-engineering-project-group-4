package at.fhtechnikum;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.tuple;

public class ChargingPointStepDefinition {
    private final ChargingStationManager stationManager = new ChargingStationManager();
    private List<ChargingPoint> pointList;
    private Throwable pointCreationFailure;

    @Given("the following Charging Stations are available:")
    public void stationsAreAvailable(final DataTable table) {
        for (final Map<String, String> row : table.asMaps(String.class, String.class)) {
            stationManager.createChargingStation(row.get("stationId"), row.get("stationName"));
        }
    }

    @Then("there are {int} Charging Stations available")
    public void stationCountIs(final int expectedCount) {
        assertThat(stationManager.getAllChargingStations()).hasSize(expectedCount);
    }

    @Then("the Charging Station {string} contains {int} Charging Points")
    public void stationHasPointCount(final String stationId, final int expectedCount) {
        final ChargingStation station = stationManager.getChargingStation(stationId);
        assertThat(station).isNotNull();
        assertThat(station.getChargingPoints()).hasSize(expectedCount);
    }

    @Given("the Charging Stations have the following Charging Points:")
    public void stationsHavePoints(final DataTable table) {
        for (final Map<String, String> row : table.asMaps(String.class, String.class)) {
            stationManager.createChargingPoint(row.get("stationId"), row.get("chargingPointId"),
                    ChargingMode.valueOf(row.get("chargingMode")));
        }
    }

    @When("the Owner creates the Charging Point {string} with Charging Mode {string} at the Charging Station {string}")
    public void createPoint(final String pointId, final String mode, final String stationId) {
        final ChargingPoint point = stationManager.createChargingPoint(stationId, pointId, ChargingMode.valueOf(mode));
        assertThat(point.getChargingPointId()).isEqualTo(pointId);
        assertThat(point.getChargingStation()).isSameAs(stationManager.getChargingStation(stationId));
        assertThat(point.getChargingStation().getChargingPoint(pointId)).isSameAs(point);
        assertThat(point.getOperatingStatus()).isEqualTo(OperatingStatus.AVAILABLE);
        assertThat(point.isAvailable()).isTrue();
    }

    @Then("the Charging Point {string} at the Charging Station {string} has the Charging Mode {string}")
    public void pointHasMode(final String pointId, final String stationId, final String mode) {
        assertThat(requirePoint(stationId, pointId).getChargingMode()).isEqualTo(ChargingMode.valueOf(mode));
    }

    @Then("the Charging Point {string} at the Charging Station {string} has the Operating Status {string}")
    public void pointHasStatus(final String pointId, final String stationId, final String status) {
        assertThat(requirePoint(stationId, pointId).getOperatingStatus())
                .isEqualTo(OperatingStatus.valueOf(status.toUpperCase(Locale.ROOT)));
    }

    @When("the Owner reads the Charging Points of the Charging Station {string}")
    public void readPoints(final String stationId) {
        final ChargingStation station = stationManager.getChargingStation(stationId);
        assertThat(station).isNotNull();
        pointList = station.getChargingPoints();
        assertThat(pointList).allSatisfy(point -> assertThat(point.getChargingStation()).isSameAs(station));
    }

    @Then("the following Charging Points are shown:")
    public void pointListContains(final DataTable table) {
        assertThat(pointList)
                .extracting(ChargingPoint::getChargingPointId, ChargingPoint::getChargingMode,
                        ChargingPoint::getOperatingStatus)
                .containsExactlyInAnyOrderElementsOf(table.asMaps(String.class, String.class).stream()
                        .map(row -> tuple(row.get("chargingPointId"), ChargingMode.valueOf(row.get("chargingMode")),
                                OperatingStatus.valueOf(row.get("operatingStatus").toUpperCase(Locale.ROOT))))
                        .toList());
    }

    @Then("{int} Charging Points are shown")
    public void pointListHasSize(final int expectedCount) {
        assertThat(pointList).hasSize(expectedCount);
    }

    @Then("{int} of them have the Charging Mode {string}")
    public void pointListHasModeCount(final int expectedCount, final String mode) {
        assertThat(pointList).filteredOn(point -> point.getChargingMode() == ChargingMode.valueOf(mode))
                .hasSize(expectedCount);
    }

    @When("the Owner tries to create the Charging Point {string} with Charging Mode {string} at the Charging Station {string}")
    public void tryCreatePoint(final String chargingPointId, final String chargingMode, final String stationId) {
        final ChargingMode mode = ChargingMode.valueOf(chargingMode);
        // Preserve empty and whitespace-only IDs from the scenario outline for domain validation.
        pointCreationFailure = catchThrowable(() -> stationManager.createChargingPoint(stationId, chargingPointId, mode));
    }

    @When("a Charging Point is constructed without {string}")
    public void constructPointWithoutRequiredField(final String field) {
        final String pointId = "chargingPointId".equals(field) ? null : "CS02-CP3";
        final ChargingMode mode = "chargingMode".equals(field) ? null : ChargingMode.AC;
        final ChargingStation station = "chargingStation".equals(field) ? null : stationManager.getChargingStation("CS02");
        pointCreationFailure = catchThrowable(() -> new ChargingPoint(pointId, mode, station));
    }

    @Then("Charging Point creation is rejected with {string}")
    public void pointCreationIsRejected(final String message) {
        assertThat(pointCreationFailure).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    @Then("the Charging Point {string} remains attached only to the Charging Station {string}")
    public void pointRemainsAttached(final String pointId, final String stationId) {
        final ChargingStation station = stationManager.getChargingStation(stationId);
        final ChargingPoint point = requirePoint(stationId, pointId);
        assertThatThrownBy(() -> station.getChargingPoints().remove(point))
                .isInstanceOf(UnsupportedOperationException.class);
        final ChargingStation otherStation = stationManager.createChargingStation("OTHER", "Other Station");
        assertThatThrownBy(() -> otherStation.addChargingPoint(point))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Charging point belongs to another station");
        assertThat(otherStation.getChargingPoints()).isEmpty();
        assertThat(point.getChargingStation()).isSameAs(station);
        assertThat(station.getChargingPoints()).contains(point);
    }

    private ChargingPoint requirePoint(final String stationId, final String pointId) {
        final ChargingStation station = stationManager.getChargingStation(stationId);
        assertThat(station).isNotNull();
        final ChargingPoint point = station.getChargingPoint(pointId);
        assertThat(point).isNotNull();
        assertThat(point.getChargingPointId()).isEqualTo(pointId);
        assertThat(point.getChargingStation()).isSameAs(station);
        return point;
    }
}
