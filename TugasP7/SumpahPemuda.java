/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author Smsll
 */
public class SumpahPemuda {
    public static void main(String[] args) {
        KalimatSumpahPemuda sumpahPemuda = new KalimatSumpahPemuda("Kami Putra dan Putri Indonesia");
        sumpahPemuda.sumpahPertama();
        sumpahPemuda.sumpahKedua();
        sumpahPemuda.sumpahKetiga();
    }
}

class KalimatSumpahPemuda{
    String teksPertama;
    
    KalimatSumpahPemuda (String pertama){
        this.teksPertama = pertama;
    }
    
    void sumpahPertama(){
        System.out.println(this.teksPertama + ", mengaku bertumpah darah yang satu, tanah air Indonesia.");
    }
    
    void sumpahKedua(){
        System.out.println(this.teksPertama + ", mengaku berbangsa yang satu, bangsa Indonesia.");
    }
    
    void sumpahKetiga(){
        System.out.println(this.teksPertama + ", menjunjung bahasa persatuan, bahasa Indonesia.");
    }
    
    
}