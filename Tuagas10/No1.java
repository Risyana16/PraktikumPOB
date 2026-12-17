/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tuagas10;

class Bentuk{
    double luas(){
        return 0;
    }
    
}

class PersegiPanjang extends Bentuk{
    double panjang;
    double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    double luas() {
        return panjang * lebar;
        
    }
}

class BujurSangkar extends Bentuk{
    double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double luas() {
        return sisi*sisi;
    }
    
    
}

class Segitiga extends Bentuk{
    double alas;
    double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    @Override
    double luas(){
        return alas*tinggi;
    }
    
    
}

class Lingkaran extends Bentuk{
    double r;

    public Lingkaran(double r) {
        this.r = r;
    }
    @Override
    double luas(){
        return 3.14*r*r;
    }
}


public class No1 {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang(10,9);
        BujurSangkar bs = new BujurSangkar(10);
        Segitiga s = new Segitiga(10,5);
        Lingkaran l =new Lingkaran(7);
        System.out.println("Luas Persegi panjang : "+pp.luas());
        System.out.println("Luas Bujur Sangkar : "+bs.luas());
        System.out.println("Luas Segitiga : "+s.luas());
        System.out.println("Luas Lingkaran : "+l.luas());
        
       
    }
            
}
