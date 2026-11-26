/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas7;

class Civitas {
    String nama;
    String status;

    void tampilkanData() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status + " Fakultas Teknik");
        System.out.println("-----------------------------------");
    }
}

class Dosen extends Civitas {
    Dosen(String nama) {
        this.nama = nama;
        this.status = "Dosen";
    }
}

class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        this.nama = nama;
        this.status = "Mahasiswa";
    }
}

class Staff extends Civitas {
    Staff(String nama) {
        this.nama = nama;
        this.status = "Staff";
    }
}

public class No6 {
    public static void main(String[] args) {
        Dosen dsn = new Dosen("Lalan Jaelani S.T,M.Kom");
        Mahasiswa mhs = new Mahasiswa("Risyana Wahyu");
        Staff stf = new Staff("Papih S.T");

        dsn.tampilkanData();
        mhs.tampilkanData();
        stf.tampilkanData();
    }
}
