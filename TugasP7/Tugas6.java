/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author Smsll
 */

class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampilData() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}

// Class Dosen
class Dosen extends Civitas {
    Dosen(String nama) {
        super(nama, "Dosen");
    }
}

// Class Mahasiswa
class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        super(nama, "Mahasiswa");
    }
}

// Class Staff
class Staff extends Civitas {
    Staff(String nama) {
        super(nama, "Staff");
    }
}

public class Tugas6 {
    public static void main(String[] args) {

        Dosen dosen = new Dosen("Pak Ahmad");
        Mahasiswa mahasiswa = new Mahasiswa("Samsul");
        Staff staff = new Staff("Bu Siti");

        System.out.println("=== CIVITAS AKADEMIKA FAKULTAS TEKNIK ===");

        System.out.println("\nData Dosen:");
        dosen.tampilData();

        System.out.println("\nData Mahasiswa:");
        mahasiswa.tampilData();

        System.out.println("\nData Staff:");
        staff.tampilData();
    }
}
