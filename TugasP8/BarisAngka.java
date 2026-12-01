/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */

class Deret{
    int angka;
    
    Deret(int angka){
        this.angka = angka;
    }
}

public class BarisAngka {
    static void tampilkan(Deret data){
        for(int i = 0; i < 5; i++){
            System.out.print(data.angka + " ");
            data.angka = data.angka * 2;
        }
    }
    
    public static void main(String[] args) {
        Deret nilai = new Deret(6);
        tampilkan(nilai);
    }
}
