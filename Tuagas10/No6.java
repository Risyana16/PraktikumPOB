package Tuagas10;

// Superclass diubah menjadi abstract class
abstract class Produk6 {
    protected String judul;
    protected String penulis;

    public Produk6(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    // Abstract method (wajib di-override oleh subclass)
    public abstract String getInfoProduk();
}

class Komik6 extends Produk6 {
    int jumlahHalaman;

    public Komik6(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Jumlah Halaman: " + jumlahHalaman + " hal";
    }
}

class Games6 extends Produk6 {
    int waktuMain;

    public Games6(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class No6 {
    public static void main(String[] args) {
        Komik6 komik = new Komik6(100, "Naruto", "Masashi Kishimoto");
        Games6 game = new Games6(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
