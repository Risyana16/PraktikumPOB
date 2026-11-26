/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas7;

class Penjumlahan {
    int tambah(int n) {
        if (n == 1) {
            return 1; 
        } else {
            return n + tambah(n - 1); 
        }
    }
}

public class No5 {
    public static void main(String[] args) {
        Penjumlahan pj = new Penjumlahan();
        System.out.println("Hasil penjumlahan = " + pj.tambah(4));
    }
}
