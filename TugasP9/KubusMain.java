/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author Smsll
 */

class Kubus {
    // Property dengan akses private
    private double sisi;

    // Method public untuk mengisi nilai sisi
    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    // Method public untuk menghitung volume
    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class KubusMain {
    public static void main(String[] args) {

        // Membuat objek kubus
        Kubus kubus = new Kubus();

        // Mengisi nilai sisi
        kubus.setSisi(5);

        // Menghitung dan menampilkan volume
        System.out.println("Volume Kubus: " + kubus.hitungVolume());
    }
}
