
package Tuagas10;


class Produk4 {
    // Hak akses diubah menjadi protected
    protected String judul;
    protected String penulis;

    public Produk4(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik4 extends Produk4 {
    int jumlahHalaman;

    public Komik4(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumlahHalaman + " hal";
    }
}

class Games4 extends Produk4 {
    int waktuMain;

    public Games4(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class No4 {
    public static void main(String[] args) {
        Komik4 komik = new Komik4(100, "Naruto", "Masashi Kishimoto");
        Games4 game = new Games4(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}

