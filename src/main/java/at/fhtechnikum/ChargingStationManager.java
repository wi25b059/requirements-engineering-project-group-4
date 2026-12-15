package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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
        return new ChargingPoint(chargingPointId, chargingMode, requireChargingStation(stationId));
    }

    public void updateOperatingStatus(final String stationId, final String chargingPointId, final OperatingStatus operatingStatus) {
        // TODO
    }

    public void deleteChargingPoint(final String stationId, final String chargingPointId) {
        // TODO
    }

    public void setStationPricing(final String stationId, final StationPricing stationPricing) {
        requireChargingStation(stationId).setStationPricing(stationPricing);
    }

    public StationPricing getStationPricing(final String stationId) {
        return requireChargingStation(stationId).getStationPricing();
    }

    public void deleteStationPricing(final String stationId) {
        // TODO
    }

    public String getNetworkStatus() {
        String networkStatus = "Network Status:";
        if (chargingStations.isEmpty()) {
            networkStatus += "\n  no Charging Stations";
        }
        for (final ChargingStation station : chargingStations) {
            networkStatus += "\n" + station.getStationId() + " " + station.getStationName();
            networkStatus += "\n  " + formatStationPricing(station.getStationPricing());
            for (final ChargingPoint point : station.getChargingPoints()) {
                networkStatus += "\n  " + point.getChargingPointId() + " (" + point.getChargingMode() + "): "
                        + formatOperatingStatus(point.getOperatingStatus());
            }
        }
        return networkStatus;
    }

    public String getNetworkStatus(final String stationId) {
        // TODO Auto-generated return
        return null;
    }

    public List<ChargingPoint> getAvailableChargingPoints() {
        // TODO Auto-generated return
        return null;
    }

    private ChargingStation requireChargingStation(final String stationId) {
        final ChargingStation station = getChargingStation(stationId);
        if (station == null) {
            throw new IllegalArgumentException("Station not found: " + stationId);
        }
        return station;
    }

    private String formatStationPricing(final StationPricing pricing) {
        if (pricing == null) {
            return "no Station Pricing";
        }
        return String.format(Locale.US, "AC: %.2f EUR/kWh, %.2f EUR/min | DC: %.2f EUR/kWh, %.2f EUR/min",
                pricing.getEnergyPrice(ChargingMode.AC), pricing.getParkingPrice(ChargingMode.AC),
                pricing.getEnergyPrice(ChargingMode.DC), pricing.getParkingPrice(ChargingMode.DC));
    }

    private String formatOperatingStatus(final OperatingStatus operatingStatus) {
        return switch (operatingStatus) {
            case AVAILABLE -> "available";
            case OCCUPIED -> "occupied";
            case OUT_OF_ORDER -> "out of order";
        };
    }

}
