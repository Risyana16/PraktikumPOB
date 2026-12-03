/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

class DataNilai {
    double[] nilai;
    double rataRata;

    public DataNilai(double... nilai) {
        this.nilai = nilai;
    }

    public DataNilai hitungRataRata() {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        this.rataRata = (nilai.length > 0) ? (total / nilai.length) : 0;
        return this;
    }
}

public class no6 {
    public static void main(String[] args) {
        DataNilai data = new DataNilai(80, 90, 75, 85, 95);
        DataNilai hasil = data.hitungRataRata();
        
        System.out.println("Nilai rata-rata adalah: " + hasil.rataRata);
    }
}
