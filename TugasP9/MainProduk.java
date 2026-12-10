/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author Smsll
 */

class Produk {
    String judul;
    String penulis;

    // Constructor
    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

// Class Komik mewarisi Produk
class Komik extends Produk {

    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul Komik   : " + judul);
        System.out.println("Penulis Komik : " + penulis);
    }
}

// Class Games mewarisi Produk
class Games extends Produk {

    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul Games   : " + judul);
        System.out.println("Penulis Games : " + penulis);
    }
}

public class MainProduk {
    public static void main(String[] args) {

        // Membuat objek Komik
        Komik komik = new Komik("One Piece", "Eiichiro Oda");

        // Membuat objek Games
        Games games = new Games("Minecraft", "Markus Persson");

        // Memanggil method
        System.out.println("=== INFORMASI KOMIK ===");
        komik.getInfoProduk();

        System.out.println();

        System.out.println("=== INFORMASI GAMES ===");
        games.getInfoProduk();
    }
}
