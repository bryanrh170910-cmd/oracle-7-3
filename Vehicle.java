package vehicles_step1;

/**
 * Class Vehicle merepresentasikan objek kendaraan untuk membandingkan
 * penggunaan static variable (milik class) dan instance variable (milik objek).
 * Implementasi sesuai Latihan Nomor 1.
 */
public class Vehicle {
    // Static variable: hanya ada satu salinan di memori untuk seluruh instance
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // Instance variable: setiap objek Vehicle memiliki salinan nilainya masing-masing
    private String chassisNo;
    private String model;

    /**
     * Constructor Vehicle menerima parameter model, menambah jumlah kendaraan,
     * membuat nomor chassis otomatis, dan menampilkan pesan produksi.
     *
     * @param model nama model kendaraan
     */
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    // Getter dan Setter untuk instance variable chassisNo
    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    // Getter dan Setter untuk instance variable model
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Menampilkan informasi lengkap kendaraan (make, model, dan chassis number)
     * dalam baris yang terpisah.
     */
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE +
               "\nThe model type is " + model +
               "\nThe chassis number is " + chassisNo;
    }
}
