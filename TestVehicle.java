package vehicles_step1;

/**
 * Driver class untuk menguji class Vehicle pada Latihan Nomor 1.
 */
public class TestVehicle {
    public static void main(String[] args) {
        // Mengakses static variable langsung melalui nama class sebelum objek dibuat
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        // Membuat instance pertama (vehicle1) dan menampilkan detailnya
        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1.toString());

        // Membuat instance kedua (vehicle2) dan menampilkan detailnya
        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2.toString());

        // Menampilkan total kendaraan yang telah diproduksi
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
