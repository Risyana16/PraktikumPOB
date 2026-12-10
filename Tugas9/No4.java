/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas9;

class Hewan {
    protected String nama;

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {
    public Kucing(String nama) {
        this.nama = nama;
    }

    public String display() {
        return nama;
    }
}

public class No4 {
    public static void main(String[] args) {
        Kucing K = new Kucing("Mochi");
        System.out.println("Nama hewan: " + K.display());
        K.makan();
    }
}
