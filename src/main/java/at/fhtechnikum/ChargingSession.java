package at.fhtechnikum;

public class ChargingSession extends Transaction {
    private double chargedEnergy;

    private int chargingTime;

    private boolean active;

    public ChargingStation chargingStation;

    public ChargingPoint chargingPoint;

    public StationPricing pricingAtStart;

    public double stop(final double chargedEnergy, final int chargingTime) {
        // TODO Auto-generated return
        return 0;
    }

    public double calculateSessionCost() {
        // TODO Auto-generated return
        return 0;
    }

    public boolean isActive() {
        // TODO Auto-generated return
        return false;
    }

    public String getDescription() {
        // TODO Auto-generated return
        return null;
    }

}
