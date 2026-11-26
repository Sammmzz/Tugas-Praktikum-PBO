/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author Smsll
 */
public class Tugas2 {
    public static void main(String[] args) {
        PersegiPanjang pPanjangg = new PersegiPanjang();
        pPanjangg.hitungKeliling(5, 2);
        
        String nama = "arip";
        
    }
    
}

class PersegiPanjang{
    int panjang;
    int lebar;
    
    public void hitungKeliling(int a, int b){ 
        this.panjang = a;
        this.lebar = b;
        int keliling = 2 * panjang + 2 * lebar;
        System.out.println("Keliling : " + keliling);
    }
}
