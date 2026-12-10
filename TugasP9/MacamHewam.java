/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author Smsll
 */

class Hewan {
    int berkaki;
    
    Hewan(int jmlhKaki){
        this.berkaki = jmlhKaki;
    }
    
    int getKaki(){
        return berkaki;
    }
    
}


class Ayam extends Hewan {
    String nama;
    
    Ayam(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }     
    
}

class Kangguru extends Hewan {
    String nama;
    
    Kangguru(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }     
    
}

class Bebek extends Hewan {
    String nama;
    
    Bebek(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
}

// hewan kaki 6
    
    class Capung extends Hewan {
    String nama;
    
    Capung(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    }
    
    class KupuKupu extends Hewan {
    String nama;
    
    KupuKupu(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }
    
    class Nyamuk extends Hewan {
    String nama;
    
    Nyamuk(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }

// kaki 4

    class Kucing extends Hewan {
    String nama;
    
    Kucing(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }

    class Anjing extends Hewan {
    String nama;
    
    Anjing(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }

    class Kuda extends Hewan {
    String nama;
    
    Kuda(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }

// hewan berkaki 8

    class Kepiting extends Hewan {
    String nama;
    
    Kepiting(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }

    class Belalang extends Hewan {
    String nama;
    
    Belalang(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }

    class LabaLaba extends Hewan {
    String nama;
    
    LabaLaba(String nama, int jmlhKaki){
        super(jmlhKaki);
        this.nama = nama;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    }


    



public class MacamHewam {
    public static void main(String[] args) {
        Hewan kaki2 = new Hewan(2);
        Hewan kaki6 = new Hewan(6);
        Hewan kaki4 = new Hewan(4);
        Hewan kaki8 = new Hewan(8);
        
        // hewan berkaki 2
        Ayam aym = new Ayam("Ayam", 2);
        Bebek bbk = new Bebek("Bebek", 2);
        Kangguru kgr = new Kangguru("Kangguru", 2);
        
        // hewan berkaki 6
        KupuKupu kupu = new KupuKupu("KupuKupu", 6);
        Nyamuk nymk = new Nyamuk("Nyamuk", 6);
        Capung cpng = new Capung("Capung", 6);
        
        // hewan berkaki 4
        Kucing kcng = new Kucing("Kucing", 4);
        Anjing ajg = new Anjing("Anjing", 4);
        Kuda kda = new Kuda("Kuda", 4);
        
        // hewan berkaki 8
        Kepiting kpt = new Kepiting("Kepiting", 8);
        LabaLaba lba = new LabaLaba("Laba Laba", 8);
        Belalang blg = new Belalang("Belalang", 8);
         
        System.out.println("Hewan Berkaki " + kaki2.getKaki() + " : " + bbk.getNama() + ", " + aym.getNama() + ", " + kgr.getNama());
        System.out.println("Hewan Berkaki " + kaki6.getKaki() + " : " + kupu.getNama() + ", " + nymk.getNama() + ", " + cpng.getNama());
        System.out.println("Hewan Berkaki " + kaki4.getKaki() + " : " + kcng.getNama() + ", " + ajg.getNama() + ", " + kda.getNama());
        System.out.println("Hewan Berkaki " + kaki8.getKaki() + " : " + kpt.getNama() + ", " + lba.getNama() + ", " + blg.getNama());
        

        
    }

}
