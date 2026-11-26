/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

import java.util.Scanner;

/**
 *
 * @author Smsll
 */
public class TebakTanggal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menebak tebakT = new Menebak();
        
        System.out.println("Program menebak tanggal lahir");
        System.out.println("Ikuti petunjuk.......");
        System.out.println("Pikirkan bulan dan tanggal lahir kamu!");
        System.out.println("1. Bulan lahir di kali 2");
        System.out.println("2. Tambahkan 5");
        System.out.println("3. Kalikan 50");
        System.out.println("4. Tambahkan tanggal lahir");
        System.out.println("5. kurangi 250");
        
        System.out.print("Masukan hasil perhitungan : ");
        int hasil = input.nextInt();
        
        tebakT.tebak(hasil);
        
    }
}

class Menebak{
    
    public void tebak(int hasil){
        int bulan = hasil / 100;
        int tanggal = hasil % 100;
        
        String[] namaBulan = {"","Januari", "Februari", "Maret", "April", "Mei","Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"};
        
        if((bulan >= 1) && (bulan <= 12) && (tanggal >= 1) && (tanggal <= 31)){
            System.out.println("Tanggal lahir kamu adalah : " + tanggal + " " + namaBulan[bulan]);
        }else {
            System.out.println("Hasil tidak valid");
        }
    }
}
