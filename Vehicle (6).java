package vehicles;

/**
 * Class Vehicle (Versi Final - Latihan Nomor 1 s.d. 4).
 * Mengimplementasikan static variable, instance variable, dan nested static class Engine
 * yang mewarisi Vehicle.
 */
public class Vehicle {
    // Static variable milik class Vehicle
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // Instance variable milik setiap objek Vehicle
    private String chassisNo;
    private String model;

    /**
     * Constructor utama Vehicle untuk inisialisasi model dan nomor chassis otomatis.
     *
     * @param model nama model kendaraan
     */
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    /**
     * Nested static class Engine yang mewarisi (extends) class Vehicle.
     * Dapat mengakses informasi mesin sekaligus mewarisi atribut dan method dari Vehicle.
     */
    public static class Engine extends Vehicle {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        /**
         * Constructor Engine meneruskan parameter model ke constructor superclass (Vehicle).
         *
         * @param model nama model kendaraan
         */
        public Engine(String model) {
            super(model);
        }

        public static String getMAKE() {
            return MAKE;
        }

        public static int getCAPACITY() {
            return CAPACITY;
        }
    }

    public static void setMake(String make) {
        MAKE = make;
    }

    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    /**
     * Mengembalikan representasi string lengkap dari kendaraan beserta spesifikasi mesin.
     */
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE +
               "\nThe model type is " + model +
               "\nThe chassis number is " + chassisNo +
               "\nThe engine make is " + Engine.getMAKE() +
               "\nThe engine capacity is " + Engine.getCAPACITY() + "cc";
    }
}
