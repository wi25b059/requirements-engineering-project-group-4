package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;

public class ChargingStationManager {
    public List<ChargingStation> chargingStations = new ArrayList<>();

    public ChargingStation createChargingStation(final String stationId, final String stationName) {
        final ChargingStation station = new ChargingStation(stationId, stationName);
        if (getChargingStation(stationId) != null) {
            throw new IllegalArgumentException("Station already exists: " + stationId);
        }
        chargingStations.add(station);
        return station;
    }

    public ChargingStation getChargingStation(final String stationId) {
        return chargingStations.stream()
                .filter(station -> station.getStationId().equals(stationId))
                .findFirst()
                .orElse(null);
    }

    public List<ChargingStation> getAllChargingStations() {
        return List.copyOf(chargingStations);
    }

    public void updateChargingStation(final String stationId, final String stationName) {
        // TODO
    }

    public void deleteChargingStation(final String stationId) {
        // TODO
    }

    public ChargingPoint createChargingPoint(final String stationId, final String chargingPointId, final ChargingMode chargingMode) {
        final ChargingStation station = getChargingStation(stationId);
        if (station == null) {
            throw new IllegalArgumentException("Station not found: " + stationId);
        }
        return new ChargingPoint(chargingPointId, chargingMode, station);
    }

    public void updateOperatingStatus(final String stationId, final String chargingPointId, final OperatingStatus operatingStatus) {
        // TODO
    }

    public void deleteChargingPoint(final String stationId, final String chargingPointId) {
        // TODO
    }

    public void setStationPricing(final String stationId, final StationPricing stationPricing) {
        // TODO
    }

    public StationPricing getStationPricing(final String stationId) {
        // TODO Auto-generated return
        return null;
    }

    public void deleteStationPricing(final String stationId) {
        // TODO
    }

    public String getNetworkStatus() {
        // TODO Auto-generated return
        return null;
    }

    public String getNetworkStatus(final String stationId) {
        // TODO Auto-generated return
        return null;
    }

    public List<ChargingPoint> getAvailableChargingPoints() {
        // TODO Auto-generated return
        return null;
    }

}
