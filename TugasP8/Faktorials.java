/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */
public class Faktorials {
    
    static void hitung(int nilai){
        int n = nilai;
        int hasil = nilai;
        for(int i = n-1; i > 0; i--){
            hasil = hasil * i;
            
        }
        
        System.out.println("Hasil : " + hasil);
    }
    
    public static void main(String[] args) {
        hitung(5);
    }
}
