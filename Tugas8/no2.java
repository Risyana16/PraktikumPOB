/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

import java.util.Scanner;

public class no2 {
    int basis;
    int eksponen;

    public no2(int basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    public long hitungPangkat() {
        long hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan pokok (basis): ");
        int b = input.nextInt();
        System.out.print("Masukkan pangkat (eksponen): ");
        int e = input.nextInt();

        no2 p = new no2(b, e);
        System.out.println(b + " pangkat " + e + " = " + p.hitungPangkat());
    }
}
