
package Tugas8;

import java.util.Scanner;

public class no1 {
    int angka;

    public no1(int angka) {
        this.angka = angka;
    }

    public long hitungFaktorial() {
        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int n = input.nextInt();

        no1 f = new no1(n);
        System.out.println("Nilai faktorial dari " + n + "! adalah: " + f.hitungFaktorial());
    }
}
