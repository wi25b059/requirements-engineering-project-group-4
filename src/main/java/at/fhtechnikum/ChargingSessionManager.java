package at.fhtechnikum;

import java.util.ArrayList;
import java.util.List;

public class ChargingSessionManager {
    public ChargingStationManager stationManager;

    public CustomerManager customerManager;

    public List<ChargingSession> activeSessions = new ArrayList<>();

    public ChargingSession startChargingSession(final String customerId, final String stationId, final String chargingPointId) {
        // TODO Auto-generated return
        return null;
    }

    public double stopChargingSession(final String sessionId, final double chargedEnergy, final int chargingTime) {
        // TODO Auto-generated return
        return 0;
    }

    public ChargingSession getActiveChargingSession(final String sessionId) {
        // TODO Auto-generated return
        return null;
    }

}
