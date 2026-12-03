/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

class PersegiPanjang {
    int panjang;
    int lebar;

    public PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public int hitungLuas() {
        return panjang * lebar;
    }
}

public class no5 {
    public static int hitungLuasArsir(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }

    public static void main(String[] args) {
        PersegiPanjang bidangBesar = new PersegiPanjang(10, 5);
        PersegiPanjang bidangKecil = new PersegiPanjang(8, 4);

        int luasHitam = hitungLuasArsir(bidangBesar, bidangKecil);
        System.out.println("Luas bidang berwarna hitam adalah: " + luasHitam);
    }
}
