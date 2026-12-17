/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP10;

/**
 *
 * @author Smsll
 */

// Kelas Induk
class Bentuk {
    public double luas() {
        return 0;
    }
}

// Kelas Turunan 1: Persegi Panjang
class PersegiPanjang extends Bentuk {
    private double panjang;
    private double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

// Kelas Turunan 2: Bujur Sangkar
class BujurSangkar extends Bentuk {
    private double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

// Kelas Turunan 3: Segitiga
class Segitiga extends Bentuk {
    private double alas;
    private double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

// Kelas Turunan 4: Lingkaran
class Lingkaran extends Bentuk {
    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

// Kelas Utama (Main) untuk menguji polimorfisme
public class Polimorfisme {
    public static void main(String[] args) {
        Bentuk[] daftarBentuk = {
            new PersegiPanjang(10, 5),
            new BujurSangkar(6),
            new Segitiga(8, 4),
            new Lingkaran(7)
        };

        for (Bentuk b : daftarBentuk) {
            System.out.printf("%-15s : %.2f%n", b.getClass().getSimpleName(), b.luas());
        }
    }
}