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
class Produkk {
    String judul;
    String penulis;

    // Constructor kelas Produkk
    Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Method yang akan di-override oleh subclass dan mengembalikan String
    String getInfoProduk() {
        return "Judul   : " + judul + "\n"
             + "Penulis : " + penulis;
    }
}

// Subclass 1: Komik mewarisi Produkk
class Komik extends Produkk {
    int jumlahHalaman;

    // Constructor Komik
    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    String getInfoProduk() {
        return "Judul          : " + judul + "\n"
             + "Penulis        : " + penulis + "\n"
             + "Jumlah Halaman : " + jumlahHalaman;
    }
}

// Subclass 2: Games mewarisi Produkk
class Games extends Produkk {
    int waktuMain;

    // Constructor Games
    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        return "Judul      : " + judul + "\n"
             + "Penulis    : " + penulis + "\n"
             + "Waktu Main : " + waktuMain + " jam";
    }
}

public class MainKomik {
    public static void main(String[] args) {

        // Membuat objek Komik
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");

        // Membuat objek Games
        Games games = new Games(3, "Minecraft", "Markus Persson");

        // Menampilkan informasi Komik (mengambil nilai return dari method override)
        System.out.println("=== INFORMASI KOMIK ===");
        System.out.println(komik.getInfoProduk());

        System.out.println();

        // Menampilkan informasi Games (mengambil nilai return dari method override)
        System.out.println("=== INFORMASI GAMES ===");
        System.out.println(games.getInfoProduk());
    }
}