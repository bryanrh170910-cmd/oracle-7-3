package vehicles_step3;

/**
 * Driver class untuk menguji nested static class Engine pada Latihan Nomor 3.
 */
public class TestVehicle {
    public static void main(String[] args) {
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        vehicle2.setMake("Seer");
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
