/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

import java.util.Scanner;

public class no3 {
    int desimal;

    public no3(int desimal) {
        this.desimal = desimal;
    }

    public String keBiner() {
        if (desimal == 0) return "0";
        
        int temp = desimal;
        String biner = "";
        while (temp > 0) {
            biner = (temp % 2) + biner;
            temp /= 2;
        }
        return biner;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (desimal): ");
        int angka = input.nextInt();

        no3 kb = new no3(angka);
        System.out.println("Bilangan biner dari " + angka + " adalah: " + kb.keBiner());
    }
}
