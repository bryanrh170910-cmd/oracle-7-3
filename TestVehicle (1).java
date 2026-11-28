package vehicles_step2;

/**
 * Driver class untuk menguji perubahan static variable MAKE pada Latihan Nomor 2.
 */
public class TestVehicle {
    public static void main(String[] args) {
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        // Mengubah static variable MAKE melalui vehicle2
        vehicle2.setMake("Seer");

        // Menampilkan kembali vehicle1 dan vehicle2 untuk melihat perubahan MAKE pada keduanya
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
