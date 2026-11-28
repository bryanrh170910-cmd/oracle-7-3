package vehicles;

/**
 * Driver class utama (Versi Final - Latihan Nomor 1 s.d. 4).
 * Menguji static variable, instance variable, perubahan nilai MAKE,
 * serta pembuatan objek nested static class Vehicle.Engine.
 */
public class TestVehicle {
    public static void main(String[] args) {
        // Menampilkan nilai awal static variable sebelum objek dibuat
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        // Membuat objek vehicle1 dan menampilkan detailnya
        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        // Membuat objek vehicle2 dan menampilkan detailnya
        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        // Mengubah static variable MAKE melalui vehicle2
        vehicle2.setMake("Seer");
        System.out.println(vehicle1.toString());
        System.out.println(vehicle2.toString());

        // Membuat objek nested static class Engine (vehicle3)
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");
        System.out.println(
            "Vehicle number " + vehicle3.getChassisNo() +
            " is a " + vehicle3.getModel() +
            " model and has an engine capacity of " + vehicle3.getCAPACITY() + "cc"
        );

        // Menampilkan total akhir kendaraan yang diproduksi
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
