package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;

public class ChargingStationManager {
    public List<ChargingStation> chargingStations = new ArrayList<>();

    public ChargingStation createChargingStation(final String stationId, final String stationName) {
        // TODO Auto-generated return
        return null;
    }

    public ChargingStation getChargingStation(final String stationId) {
        // TODO Auto-generated return
        return null;
    }

    public List<ChargingStation> getAllChargingStations() {
        // TODO Auto-generated return
        return null;
    }

    public void updateChargingStation(final String stationId, final String stationName) {
        // TODO
    }

    public void deleteChargingStation(final String stationId) {
        // TODO
    }

    public ChargingPoint createChargingPoint(final String stationId, final String chargingPointId, final ChargingMode chargingMode) {
        // TODO Auto-generated return
        return null;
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
