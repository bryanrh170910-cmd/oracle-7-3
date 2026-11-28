# Oracle Academy Java Fundamentals - 7-3: Modifier static dan Nested Class

Dokumentasi ini berisi penyelesaian lengkap modul latihan Oracle Academy Java Fundamentals bagian **7-3: Modifier static dan Nested Class**, mencakup bagian Kosakata, pembahasan konseptual pada latihan, serta kode sumber Java yang disusun per tahapan soal hingga versi final.

---

## Struktur Direktori Proyek

```text
java-fundamentals-7-3/
├── README.md
└── src/
    ├── vehicles_step1/
    │   ├── Vehicle.java
    │   └── TestVehicle.java
    ├── vehicles_step2/
    │   ├── Vehicle.java
    │   └── TestVehicle.java
    ├── vehicles_step3/
    │   ├── Vehicle.java
    │   └── TestVehicle.java
    └── vehicles/
        ├── Vehicle.java
        └── TestVehicle.java
```

Keterangan package:
- `src/vehicles_step1`: Implementasi tahap awal perbandingan `static` variable dan instance variable (Soal Nomor 1).
- `src/vehicles_step2`: Implementasi pengujian ruang memori tunggal `static` variable menggunakan `setMake("Seer")` (Soal Nomor 2).
- `src/vehicles_step3`: Implementasi nested static class `Engine` di dalam class `Vehicle` (Soal Nomor 3).
- `src/vehicles`: Package utama sesuai ketentuan modul yang memuat implementasi lengkap dari Soal Nomor 1 hingga Soal Nomor 4 (`Engine extends Vehicle`).

---

## Bagian 1: Jawaban Kosakata

| No | Definisi pada Modul | Istilah Kosakata |
| :--- | :--- | :--- |
| 1 | Sebuah method yang tersedia untuk digunakan tanpa terlebih dahulu membuat sebuah instance dari class. Method ini dideklarasikan dengan mendahului definisinya dengan modifier `static`. | **Static method** |
| 2 | Sebuah class apa pun yang diimplementasikan sebagai nested class di dalam class lain. Secara definisi, semua inner class adalah anggota dari container class melalui komposisi. | **Nested class** |
| 3 | Sebuah variable tingkat class Java apa pun yang dideklarasikan dengan modifier `static`. Ini berarti hanya satu instance dari class variable yang dapat ada di JVM, terlepas dari jumlah instance class. | **Class variable** |
| 4 | Sebuah kata kunci yang membuat sebuah variable, method, atau inner class tersedia tanpa terlebih dahulu membuat sebuah instance dari sebuah variable/class. | **`static`** |
| 5 | Sebuah inner class. Inner class didefinisikan di dalam sebuah parent atau container class dan merupakan anggota dari container class melalui komposisi. Inner class adalah satu-satunya cara Anda dapat membuat instance class melalui komposisi. | **Inner class** |
| 6 | Sebuah inner class yang tersedia untuk digunakan tanpa terlebih dahulu membuat sebuah instance dari container class. Class ini dideklarasikan dengan mendahului definisinya dengan modifier `static`. | **Static nested class** |
| 7 | Sebuah method Java apa pun yang didefinisikan dengan modifier `static`. Method ini dapat diakses di luar class ketika sebuah penentu akses `public`, `protected`, atau default mendahuluinya. Method ini bersifat private dan tidak dapat diakses di luar class ketika penentu `private` mendahuluinya. Class method tersedia tanpa terlebih dahulu membuat sebuah instance dari class. | **Class method** |
| 8 | Sebuah variable yang mungkin tersedia di luar sebuah class tanpa terlebih dahulu membuat sebuah instance dari class tersebut. Variable ini dideklarasikan dengan mendahului nama variable dengan modifier `static`. | **Static variable** |

---

## Bagian 2: Pembahasan Latihan (Coba dan Selesaikan)

### 1. Perbandingan Static Variable dan Instance Variable (`vehicles_step1`)
- **Poin 1.c - 1.e (Akses Variabel Sebelum Instansiasi):**
  - Variabel `Vehicle.MAKE` dan `Vehicle.numVehicles` dapat langsung dipanggil di dalam `main` method tanpa membuat objek `Vehicle` karena keduanya dideklarasikan dengan modifier `static` (dialokasikan pada saat class dimuat ke memori oleh JVM).
  - Sebaliknya, pemanggilan `chassisNo` secara langsung tanpa objek menyebabkan error kompilasi (*non-static variable chassisNo cannot be referenced from a static context*) karena `chassisNo` merupakan instance variable yang hanya eksis setelah objek dibuat menggunakan keyword `new`.
- **Poin 1.f - 1.m (Instansiasi dan `toString()`):**
  - Setiap pemanggilan `new Vehicle(model)` menaikkan nilai `numVehicles` sebesar 1, membentuk `chassisNo` (`ch1`, `ch2`), menyimpan nama `model` ke instance variable menggunakan `this.model = model`, dan mencetak `"Vehicle manufactured"`.
  - Method `toString()` di-override untuk menampilkan pabrikan (`MAKE`), tipe model (`model`), dan nomor chassis (`chassisNo`) dalam baris yang terpisah.

### 2. Pembuktian Ruang Memori Tunggal pada Static Variable (`vehicles_step2`)
- **Poin 2.a - 2.b (`vehicle2.setMake("Seer")`):**
  - Meskipun method `setMake("Seer")` dipanggil melalui referensi `vehicle2`, nilai `MAKE` pada `vehicle1` ikut berubah dari `"Augur"` menjadi `"Seer"`.
  - Hal ini membuktikan bahwa `static` variable disimpan dalam satu ruang memori bersama di tingkat class, bukan disalin secara terpisah pada setiap instance objek.

### 3. Nested Static Class (`vehicles_step3`)
- **Poin 3.a - 3.g (`public static class Engine`):**
  - `Engine` dideklarasikan sebagai `public static class` di dalam `Vehicle` tanpa constructor eksplisit, berisi dua konstanta `private static final` yaitu `MAKE = "Predicter"` dan `CAPACITY = 1600`, beserta getter statis `getMAKE()` dan `getCAPACITY()`.
  - Karena `Engine` adalah static nested class, method `toString()` di dalam `Vehicle` dapat mengakses spesifikasi mesin secara langsung menggunakan `Engine.getMAKE()` dan `Engine.getCAPACITY()` tanpa perlu membuat instance dari `Engine`.

### 4. Pewarisan pada Nested Static Class (`vehicles`)
- **Poin 4.a - 4.e (`public static class Engine extends Vehicle`):**
  - Dengan menambahkan `extends Vehicle`, class `Engine` menjadi subclass dari enclosing class-nya sendiri (`Vehicle`).
  - Constructor `public Engine(String model)` memanggil `super(model)` untuk menjalankan constructor `Vehicle(String model)`, sehingga `vehicle3` otomatis terhitung ke dalam `numVehicles` dan mendapatkan nomor chassis `ch3`.
  - Objek `Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune")` memiliki akses penuh ke method milik `Vehicle` (`getChassisNo()`, `getModel()`) sekaligus method milik `Engine` (`getCAPACITY()`).
- **Poin 4.f (Perbedaan Akses antara `vehicle1`/`vehicle2` dan `vehicle3`):**
  - Jika pernyataan `getCAPACITY()` dipanggil menggunakan `vehicle1` atau `vehicle2`, program akan gagal dikompilasi (*cannot find symbol: method getCAPACITY()*). Hal ini terjadi karena `vehicle1` dan `vehicle2` bertipe `Vehicle` (superclass), sehingga tidak memiliki akses ke field maupun method milik subclass-nya (`Vehicle.Engine`).

---

## Bagian 3: Panduan Kompilasi dan Eksekusi Program

Buka terminal atau Command Prompt pada direktori root proyek (sejajar dengan folder `src`), lalu jalankan perintah berikut:

### 1. Menjalankan Versi Final (Package `vehicles` - Soal 1 s.d. 4)
```bash
mkdir -p bin
javac -d bin src/vehicles/*.java
java -cp bin vehicles.TestVehicle
```

Contoh output yang dihasilkan:
```text
Manufacturer: Augur
Number of vehicles manufactured: 0
Vehicle manufactured
The vehicle is manufactured by: Augur
The model type is Vision
The chassis number is ch1
The engine make is Predicter
The engine capacity is 1600cc
Vehicle manufactured
The vehicle is manufactured by: Augur
The model type is Edict
The chassis number is ch2
The engine make is Predicter
The engine capacity is 1600cc
The vehicle is manufactured by: Seer
The model type is Vision
The chassis number is ch1
The engine make is Predicter
The engine capacity is 1600cc
The vehicle is manufactured by: Seer
The model type is Edict
The chassis number is ch2
The engine make is Predicter
The engine capacity is 1600cc
Vehicle manufactured
Vehicle number ch3 is a Fortune model and has an engine capacity of 1600cc
Number of vehicles manufactured: 3
```

### 2. Menjalankan Tahapan Soal Sebelumnya (Opsional)
- **Latihan Nomor 1 (`vehicles_step1`):**
  ```bash
  javac -d bin src/vehicles_step1/*.java
  java -cp bin vehicles_step1.TestVehicle
  ```
- **Latihan Nomor 2 (`vehicles_step2`):**
  ```bash
  javac -d bin src/vehicles_step2/*.java
  java -cp bin vehicles_step2.TestVehicle
  ```
- **Latihan Nomor 3 (`vehicles_step3`):**
  ```bash
  javac -d bin src/vehicles_step3/*.java
  java -cp bin vehicles_step3.TestVehicle
  ```
