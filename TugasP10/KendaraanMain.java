/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP10;

/**
 *
 * @author Smsll
 */
// Superclass
class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model : " + model);
    }
}

// Subclass 1: Mobil
class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== INFORMASI MOBIL ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Subclass 2: Pesawat
class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== INFORMASI PESAWAT ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Subclass 3: KapalLaut
class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== INFORMASI KAPAL LAUT ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Kelas Utama
public class KendaraanMain {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("Darat", "Toyota Avanza", "MPV");
        Pesawat pesawat = new Pesawat("Udara", "Boeing 737", "Pesawat Komersial");
        KapalLaut kapal = new KapalLaut("Laut", "KM Kelud", "Kapal Penumpang");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}