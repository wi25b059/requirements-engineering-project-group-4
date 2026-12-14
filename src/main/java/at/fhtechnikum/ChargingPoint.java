package at.fhtechnikum;

import static at.fhtechnikum.Utils.requireNonBlank;

public class ChargingPoint {
    private final String chargingPointId;

    private final ChargingMode chargingMode;

    private final ChargingStation chargingStation;

    private OperatingStatus operatingStatus;

    public ChargingPoint(final String chargingPointId, final ChargingMode chargingMode,
                         final ChargingStation chargingStation) {
        requireNonBlank(chargingPointId, "chargingPointId");
        if (chargingMode == null) {
            throw new IllegalArgumentException("chargingMode is required");
        }
        if (chargingStation == null) {
            throw new IllegalArgumentException("chargingStation is required");
        }
        this.chargingPointId = chargingPointId;
        this.chargingMode = chargingMode;
        this.chargingStation = chargingStation;
        this.operatingStatus = OperatingStatus.AVAILABLE;
        chargingStation.addChargingPoint(this);
    }

    public String getChargingPointId() {
        return chargingPointId;
    }

    public ChargingStation getChargingStation() {
        return chargingStation;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public void setOperatingStatus(final OperatingStatus operatingStatus) {
        if (operatingStatus == null) {
            throw new IllegalArgumentException("operatingStatus is required");
        }
        this.operatingStatus = operatingStatus;
    }

    public boolean isAvailable() {
        return operatingStatus == OperatingStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return "ChargingPoint{chargingPointId='" + chargingPointId + "', chargingMode=" + chargingMode
                + ", operatingStatus=" + operatingStatus + ", stationId='" + chargingStation.getStationId() + "'}";
    }

}
