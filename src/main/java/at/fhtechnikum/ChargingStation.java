package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;

public class ChargingStation {
    private String stationId;

    private String stationName;

    public StationPricing stationPricing;

    public List<ChargingPoint> chargingPoints = new ArrayList<>();

    public String getStationName() {
        // TODO Auto-generated return
        return null;
    }

    public void setStationName(final String stationName) {
        // TODO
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
        // TODO Auto-generated return
        return null;
    }

    public void setStationPricing(final StationPricing stationPricing) {
        // TODO
    }

    public StationPricing getStationPricing() {
        // TODO Auto-generated return
        return null;
    }

}
