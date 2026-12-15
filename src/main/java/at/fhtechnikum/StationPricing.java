package at.fhtechnikum;

import java.util.Objects;

public class StationPricing {
    private final double energyPriceAC;

    private final double energyPriceDC;

    private final double parkingPriceAC;

    private final double parkingPriceDC;

    public StationPricing(double energyPriceAC, double energyPriceDC, double parkingPriceAC, double parkingPriceDC) {
        if (energyPriceAC < 0 || energyPriceDC < 0 || parkingPriceAC < 0 || parkingPriceDC < 0) {
            throw new IllegalArgumentException("prices must not be negative");
        }
        this.energyPriceAC = energyPriceAC;
        this.energyPriceDC = energyPriceDC;
        this.parkingPriceAC = parkingPriceAC;
        this.parkingPriceDC = parkingPriceDC;
    }

    public double getEnergyPrice(final ChargingMode chargingMode) {
        return switch (Objects.requireNonNull(chargingMode)) {
            case AC -> energyPriceAC;
            case DC -> energyPriceDC;
        };
    }

    public double getParkingPrice(final ChargingMode chargingMode) {
        return switch (Objects.requireNonNull(chargingMode)) {
            case AC -> parkingPriceAC;
            case DC -> parkingPriceDC;
        };
    }

    @Override
    public String toString() {
        return "StationPricing{energyPriceAC=" + energyPriceAC
                + ", energyPriceDC=" + energyPriceDC
                + ", parkingPriceAC=" + parkingPriceAC
                + ", parkingPriceDC=" + parkingPriceDC + "}";
    }

}
