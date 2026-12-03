/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

class BarisanAngka {
    int[] deret;

    public BarisanAngka(int ukuran) {
        this.deret = new int[ukuran];
    }
}

public class no7 {
    public static void isiBarisan(BarisanAngka obj, int nilaiAwal) {
        int nilai = nilaiAwal;
        for (int i = 0; i < obj.deret.length; i++) {
            obj.deret[i] = nilai;
            nilai *= 2;
        }
    }

    public static void main(String[] args) {
        BarisanAngka barisan = new BarisanAngka(5);
        isiBarisan(barisan, 6);

        System.out.print("Barisan angka: {");
        for (int i = 0; i < barisan.deret.length; i++) {
            System.out.print(barisan.deret[i]);
            if (i < barisan.deret.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}