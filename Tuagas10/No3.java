
package Tuagas10;

class Produk3 {
    String judul;
    String penulis;

    public Produk3(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik3 extends Produk3 {
    int jumlahHalaman;

    public Komik3(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumlahHalaman + " hal";
    }
}

class Games3 extends Produk3 {
    int waktuMain;

    public Games3(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class No3 {
    public static void main(String[] args) {
        Komik3 komik = new Komik3(100, "Naruto", "Masashi Kishimoto");
        Games3 game = new Games3(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}

