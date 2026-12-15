package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;

import static at.fhtechnikum.Utils.requireNonBlank;

public class ChargingStation {
    private final String stationId;

    private String stationName;

    private StationPricing stationPricing;

    private final List<ChargingPoint> chargingPoints = new ArrayList<>();

    public ChargingStation(final String stationId, final String stationName) {
        this.stationId = requireNonBlank(stationId, "stationId");
        this.stationName = requireNonBlank(stationName, "stationName");
    }

    public String getStationId() {
        return stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(final String stationName) {
        this.stationName = requireNonBlank(stationName, "stationName");
    }

    public void addChargingPoint(final ChargingPoint chargingPoint) {
        if (chargingPoint == null) {
            throw new IllegalArgumentException("chargingPoint is required");
        }
        if (chargingPoint.getChargingStation() != this) {
            throw new IllegalArgumentException("Charging point belongs to another station");
        }
        if (getChargingPoint(chargingPoint.getChargingPointId()) != null) {
            throw new IllegalArgumentException("Charging point already exists: " + chargingPoint.getChargingPointId());
        }
        chargingPoints.add(chargingPoint);
    }

    public void removeChargingPoint(final String chargingPointId) {
        // TODO
    }

    public ChargingPoint getChargingPoint(final String chargingPointId) {
        return chargingPoints.stream()
                .filter(point -> point.getChargingPointId().equals(chargingPointId))
                .findFirst()
                .orElse(null);
    }

    public List<ChargingPoint> getChargingPoints() {
        return List.copyOf(chargingPoints);
    }

    public void setStationPricing(final StationPricing stationPricing) {
        if (stationPricing == null) {
            throw new IllegalArgumentException("stationPricing is required");
        }
        this.stationPricing = stationPricing;
    }

    public StationPricing getStationPricing() {
        return stationPricing;
    }

    @Override
    public String toString() {
        return "ChargingStation{stationId='" + stationId + "', stationName='" + stationName + "', stationPricing='" + stationPricing + "'}";
    }

}
