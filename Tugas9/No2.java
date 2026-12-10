
package Tugas9;
class BangunDatar {
    protected double alas;
    protected double tinggi;
}

class Segitiga extends BangunDatar {
    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class No2 {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Luas segitiga: " + s.hitungLuas());
    }
}
