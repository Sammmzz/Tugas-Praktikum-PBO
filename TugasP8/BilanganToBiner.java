/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author Smsll
 */
public class BilanganToBiner {
    static void cariBiner(int bilangan){
        int angka = bilangan;
        int n = bilangan; 
        int a = 0;
        String[] biner = new String[n];
        for(int i = n; i >= 1; i--){
            if(angka % 2 == 0){
                biner[a] = "0";
            }else {
                biner[a] = "1";
            }
            
            angka = angka / 2;
            a++;
        }
        
        System.out.print("Binner : ");
        for(int i = a-1; i >= 0; i--){
            System.out.print(biner[i] + " ");
        }
    }
    
    public static void main(String[] args) {
        cariBiner(5);
    }
}
