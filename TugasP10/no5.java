/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP10;

/**
 *
 * @author Smsll
 */
class Produkk {
    protected String judul;
    protected String penulis;

    Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Setter dan Getter untuk judul
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    // Setter dan Getter untuk penulis
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    String getInfoProduk() {
        return "Judul   : " + judul + "\n"
             + "Penulis : " + penulis;
    }
}

class Komik extends Produkk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    String getInfoProduk() {
        return "Judul          : " + getJudul() + "\n"
             + "Penulis        : " + getPenulis() + "\n"
             + "Jumlah Halaman : " + jumlahHalaman;
    }
}

class Games extends Produkk {
    int waktuMain;

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        return "Judul      : " + getJudul() + "\n"
             + "Penulis    : " + getPenulis() + "\n"
             + "Waktu Main : " + waktuMain + " jam";
    }
}

public class no5 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");
        Games games = new Games(3, "Minecraft", "Markus Persson");

        // Contoh penggunaan setter
        komik.setJudul("One Piece - Edisi Baru");

        System.out.println("=== INFORMASI KOMIK ===");
        System.out.println(komik.getInfoProduk());
        System.out.println();
        System.out.println("=== INFORMASI GAMES ===");
        System.out.println(games.getInfoProduk());
    }
}