/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author Smsll
 */

class Produkk {
    String judul;
    String penulis;

    // Constructor kelas Produk
    Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

// Kelas Komik mewarisi Produk
class Komik extends Produkk {
    int jumlahHalaman;

    // Constructor Komik
    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProduk() {
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
    }
}

// Kelas Games mewarisi Produk
class Games extends Produk {
    int waktuMain;

    // Constructor Games
    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("Judul      : " + judul);
        System.out.println("Penulis    : " + penulis);
        System.out.println("Waktu Main : " + waktuMain + " jam");
    }
}

public class MainJmlhKomik {
    public static void main(String[] args) {

        // Membuat objek Komik
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");

        // Membuat objek Games
        Games games = new Games(3, "Minecraft", "Markus Persson");

        // Menampilkan informasi Komik
        System.out.println("=== INFORMASI KOMIK ===");
        komik.getInfoProduk();

        System.out.println();

        // Menampilkan informasi Games
        System.out.println("=== INFORMASI GAMES ===");
        games.getInfoProduk();
    }
}
