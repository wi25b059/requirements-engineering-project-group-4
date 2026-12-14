package at.fhtechnikum;

public class Main {
    public static final ChargingStationManager stationManager = new ChargingStationManager();

    public static final ChargingSessionManager sessionManager = new ChargingSessionManager();

    public static final CustomerManager customerManager = new CustomerManager();

    public static void main(final String[] args) {
        final ChargingStation testStation = stationManager.createChargingStation(
                "TEST-CS01", "Test Charging Station");

        System.out.printf("Created charging station: %s%n", testStation);

        System.out.println("All charging stations:");
        stationManager.getAllChargingStations().forEach(System.out::println);

        final ChargingStation retrievedStation = stationManager.getChargingStation("TEST-CS01");
        System.out.printf("Charging station retrieved by id TEST-CS01: %s%n", retrievedStation);
    }

}
