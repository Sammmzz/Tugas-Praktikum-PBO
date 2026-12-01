/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */

class Barang{
    double hargaBarang;
    int jumlahBarang;
    int diskon;

    public Barang(int hargaBarang, int jumlahBarang, int diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }
    
    public Barang(int hargaBarang, int jumlah){
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlah;
    }
    
    public Barang(int hargaBarang){
        this.hargaBarang = hargaBarang;
    }
    
    void hitTotalHarga(){
        double totalHarga = hargaBarang;
        double potongan = 0;
        
        if(jumlahBarang > 0){
            totalHarga = jumlahBarang * hargaBarang; 
        }
        
        if(diskon > 0){
            potongan = totalHarga * (diskon / 100.0);
        }
        
        
        double hasil = totalHarga - potongan;
        System.out.println("Total Yang harus di bayar : " + hasil);
    }
    
    
    
}

public class Kasir {
    public static void main(String[] args) {
        // percobaan hanya harga barang saja yang di isi
        Barang brg = new Barang(20000);
        brg.hitTotalHarga();
        
        // percobaan hanya harga barang dan jumlah saja yang di isi
        Barang brg1 = new Barang(40000, 2);
        brg1.hitTotalHarga();
        
        // percobaan semua parameter
        Barang brg2 = new Barang(50000, 2, 20);
        brg2.hitTotalHarga();
        
        
        
    
    
    
    }
}
