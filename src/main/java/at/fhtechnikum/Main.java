package at.fhtechnikum;

public class Main {
    public static final ChargingStationManager stationManager = new ChargingStationManager();

    public static final ChargingSessionManager sessionManager = new ChargingSessionManager();

    public static final CustomerManager customerManager = new CustomerManager();

    public static void main(final String[] args) {
        customerManager.createCustomer("TEST-C001", "Anna Gruber", "anna.gruber@example.at");
        customerManager.createCustomer("TEST-C002", "Lukas Hofer", "lukas.hofer@example.at");
        System.out.println("All customers:");
        customerManager.getAllCustomers().forEach(System.out::println);

        final TopUp topUp = customerManager.topUp("TEST-C001", 50.00);
        System.out.printf("%nTop-up of TEST-C001: %s%n", topUp);
        System.out.printf("Customer retrieved by id TEST-C001: %s%n", customerManager.getCustomer("TEST-C001"));
        System.out.printf("Balance of TEST-C001: %.2f EUR%n%n", customerManager.getBalance("TEST-C001"));

        final ChargingStation testStation = stationManager.createChargingStation(
                "TEST-CS01", "Test Charging Station");

        System.out.printf("Created charging station: %s%n", testStation);

        stationManager.createChargingPoint(testStation.getStationId(), "TEST-CS01-CP1", ChargingMode.AC);
        stationManager.createChargingPoint(testStation.getStationId(), "TEST-CS01-CP2", ChargingMode.DC);
        System.out.println("\nTest charging points:");
        testStation.getChargingPoints().forEach(System.out::println);

        System.out.println("\nAll charging stations:");
        stationManager.getAllChargingStations().forEach(System.out::println);

        final ChargingStation retrievedStation = stationManager.getChargingStation("TEST-CS01");
        System.out.printf("\nCharging station retrieved by id TEST-CS01: %s%n", retrievedStation);

        stationManager.setStationPricing("TEST-CS01", new StationPricing(0.45, 0.65, 0.05, 0.10));
        System.out.printf("%nStation pricing of TEST-CS01: %s%n", stationManager.getStationPricing("TEST-CS01"));

        System.out.println();
        System.out.println(stationManager.getNetworkStatus());
    }

}
