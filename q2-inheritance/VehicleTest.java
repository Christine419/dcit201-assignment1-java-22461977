// Name: Christine Agyeiwaa Opare | Student ID: 22461977 | Question: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Legon - Madina"),
            new Taxi("GR-5678-24", 20.00, true),
            new IntercityBus("AS-2468-24", 45, 40.00, "STC"),
            new VipBus("BA-1357-24", 30, 60.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
