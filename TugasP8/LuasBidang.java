/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */
class PersegiPanjang{
    int panjang;
    int lebar;
    
    PersegiPanjang(int panjang, int lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    int hitungLuas(){
        int luas = panjang * lebar;
        return luas;
    }
    
}

public class LuasBidang {
    static void cariLuasHitam(int luar, int dalam){
        System.out.println("hasil Luas hitam : " + (luar - dalam));
    }
    
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(5,10);
        PersegiPanjang dalam = new PersegiPanjang(4,8);
        
        cariLuasHitam(luar.hitungLuas(), dalam.hitungLuas());
    }
}
