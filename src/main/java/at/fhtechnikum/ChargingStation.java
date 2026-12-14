package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;

public class ChargingStation {
    private final String stationId;

    private String stationName;

    public StationPricing stationPricing;

    public List<ChargingPoint> chargingPoints = new ArrayList<>();

    public ChargingStation(final String stationId, final String stationName) {
        this.stationId = requireNonBlank(stationId, "stationId");
        this.stationName = requireNonBlank(stationName, "stationName");
    }

    private static String requireNonBlank(final String value, final String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value;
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
        // TODO
    }

    public void removeChargingPoint(final String chargingPointId) {
        // TODO
    }

    public ChargingPoint getChargingPoint(final String chargingPointId) {
        // TODO Auto-generated return
        return null;
    }

    public List<ChargingPoint> getChargingPoints() {
        return List.copyOf(chargingPoints);
    }

    public void setStationPricing(final StationPricing stationPricing) {
        // TODO
    }

    public StationPricing getStationPricing() {
        // TODO Auto-generated return
        return null;
    }

    @Override
    public String toString() {
        return "ChargingStation{stationId='" + stationId + "', stationName='" + stationName + "', stationPricing='" + stationPricing + "'}";
    }

}
