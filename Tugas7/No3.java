/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas7;

import java.util.Scanner;

class TebakLahir {
    int hitungTanggal(int bulan, int tanggal) {
        int hasil = ((((bulan * 2) + 5) * 50) + tanggal) - 250;
        return hasil;
    }
}

public class No3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TebakLahir tl = new TebakLahir();

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tanggal = input.nextInt();

        int hasilAkhir = tl.hitungTanggal(bulan, tanggal);
        System.out.println("Hasil akhir = " + hasilAkhir);
    }
}