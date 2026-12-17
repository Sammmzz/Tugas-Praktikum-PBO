/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP10;

/**
 *
 * @author Smsll
 */
abstract class Produkk {
    protected String judul;
    protected String penulis;

    Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    // Method abstract yang wajib di-override di subclass
    abstract String getInfoProduk();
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

public class no6 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");
        Games games = new Games(3, "Minecraft", "Markus Persson");

        System.out.println("=== INFORMASI KOMIK ===");
        System.out.println(komik.getInfoProduk());
        System.out.println();
        System.out.println("=== INFORMASI GAMES ===");
        System.out.println(games.getInfoProduk());
    }
}
