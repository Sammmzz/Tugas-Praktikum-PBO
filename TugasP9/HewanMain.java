/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author Smsll
 */

class Hewann {

    // Property nama
    String nama;

    // Constructor
    Hewann(String nama) {
        this.nama = nama;
    }

    // Method makan
    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

// Kucing mewarisi kelas Hewan
class Kucing extends Hewann {

    // Constructor
    Kucing(String nama) {
        super(nama);
    }

    // Method display mengembalikan nama hewan
    String display() {
        return nama;
    }
}

public class HewanMain {
    public static void main(String[] args) {

        // Membuat objek Kucing
        Kucing kucing = new Kucing("Kitty");

        // Memanggil method dari kelas Hewan
        kucing.makan();

        // Memanggil method dari kelas Kucing
        System.out.println("Nama Hewan: " + kucing.display());
    }
}
