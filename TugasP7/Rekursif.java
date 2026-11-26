/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author Smsll
 */
public class Rekursif {
    public static void main(String[] args) {
        Faktorial fk = new Faktorial();
        System.out.println("Hasil Faktorial : " + fk.hitFaktorial(5));
    }
}

class Faktorial{

    
    int hitFaktorial(int angka){
        if(angka == 1 ){
            return 1;
        }else {
            return angka * hitFaktorial(angka - 1);
        }
    }
}
