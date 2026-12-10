/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author Smsll
 */

class Segitiga{
    protected double alas;
    protected double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    public double hitungLuas(){
        double hasil = 0.5 * alas * tinggi;
        return hasil;
    }
    
    
}


public class LuasSegitiga {
    public static void main(String[] args) {
        Segitiga sgt = new Segitiga(8, 6);
        System.out.println("Hasil : " + sgt.hitungLuas());
    }
}
