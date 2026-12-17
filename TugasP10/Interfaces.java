/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP10;

/**
 *
 * @author Smsll
 */
// Interface untuk menampilkan data
interface InfoUniversitas {
    void tampilkanData();
}

// Kelas yang mengimplementasikan interface
class UniversitasCianjur implements InfoUniversitas {
    private String namaUniversitas = "Universitas Suryakancana";
    private String alamat = "Pasir Gede";
    private String telepon = "08123-3210-3123";
    private String provinsi = "Jawa Barat";
    private String negara = "Indonesia";

    @Override
    public void tampilkanData() {
        System.out.println("==========================================");
        System.out.println("          Data Universitas Cianjur        ");
        System.out.println("==========================================");
        System.out.println("Nama Universitas : " + namaUniversitas);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
        System.out.println("==========================================");
    }
}

// Kelas Utama (Main)
public class Interfaces {
    public static void main(String[] args) {
        InfoUniversitas univ = new UniversitasCianjur();
        univ.tampilkanData();
    }
}