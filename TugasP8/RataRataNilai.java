/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */

class Nilai{
    int angka1;
    int angka2;
    int angka3;

    public Nilai(int angka1, int angka2, int angka3) {
        this.angka1 = angka1;
        this.angka2 = angka2;
        this.angka3 = angka3;
    }
    
    
}

class RataRata {
    double hasil;

    public RataRata(double hasil) {
        this.hasil = hasil;
        
    }
    
    
}

public class RataRataNilai {
    
    static RataRata hitung(Nilai n){
        double rata = (n.angka1 + n.angka2 + n.angka3) / 3.0;
        
        return new RataRata(rata);
    }
    
    public static void main(String[] args) {
        Nilai n = new Nilai(70, 80, 90);
        RataRata r = hitung(n);
        
        System.out.println("Rata ratanya adalah : " + r.hasil);
        
    }
}
