/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */
public class nilaiBerpangkat {
    static void hitung(int nilai, int pangkat){
        int angka = nilai;
        int n = pangkat;
        int hasil = nilai;
        for(int i = n; i > 1; i--){
            hasil = hasil * angka;
        }
        
        System.out.println("Hasilnya : " + hasil);
    }
    
    public static void main(String[] args) {
        hitung(2, 5);
    }
}
