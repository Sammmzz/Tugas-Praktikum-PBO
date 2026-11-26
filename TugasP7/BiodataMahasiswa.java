/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author Smsll
 */
public class BiodataMahasiswa {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("5520125028", "Samsull", "IF-A");
        mhs.output();
    }
}


class Mahasiswa{
    String npm;
    String nama;
    String kelas;
    
    Mahasiswa(String npm, String nama, String kelas){
        this.npm = npm;
        this.nama = nama;
        this.kelas = kelas;
    }
    
    void output(){
        System.out.println("Biodata Mahasiswa");
        System.out.println("NPM : " + npm);
        System.out.println("Nama : " + nama);
        System.out.println("Kelas : " + kelas);
    }
}