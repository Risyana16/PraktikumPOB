/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

public class no4 {
    double hargaBarang;
    int jumlahBarang;
    double diskon;
    double totalHarga;

    // Constructor 1: Hanya harga barang
    public no4(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        this.totalHarga = hargaBarang;
    }

    // Constructor 2: Harga barang dan jumlah barang
    public no4(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        this.totalHarga = hargaBarang * jumlahBarang;
    }

    // Constructor 3: Data lengkap (harga, jumlah, dan diskon)
    public no4(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
        double subtotal = hargaBarang * jumlahBarang;
        this.totalHarga = subtotal - (subtotal * (diskon / 100.0));
    }

    public void tampilkanStruk() {
        System.out.println("Harga Satuan : Rp " + hargaBarang);
        System.out.println("Jumlah Beli  : " + jumlahBarang);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Bayar  : Rp " + totalHarga);
        System.out.println("---------------------------------");
    }

    public static void main(String[] args) {
        no4 transaksi1 = new no4(15000);
        no4 transaksi2 = new no4(15000, 3);
        no4 transaksi3 = new no4(15000, 3, 10);

        transaksi1.tampilkanStruk();
        transaksi2.tampilkanStruk();
        transaksi3.tampilkanStruk();
    }
}