package vehicles_step3;

/**
 * Class Vehicle pada Latihan Nomor 3.
 * Menambahkan nested static class Engine untuk menyimpan spesifikasi mesin.
 */
public class Vehicle {
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    private String chassisNo;
    private String model;

    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    /**
     * Nested static class Engine menyimpan konstanta spesifikasi mesin.
     * Sesuai instruksi 3.e, class ini tidak memiliki constructor eksplisit.
     */
    public static class Engine {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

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
     * Menampilkan detail kendaraan beserta informasi mesin dari nested static class Engine.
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
