package Tuagas10;

class Produk5 {
    protected String judul;
    protected String penulis;

    public Produk5(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Setter dan Getter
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

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik5 extends Produk5 {
    int jumlahHalaman;

    public Komik5(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Jumlah Halaman: " + jumlahHalaman + " hal";
    }
}

class Games5 extends Produk5 {
    int waktuMain;

    public Games5(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + getJudul() + ", Penulis: " + getPenulis() + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class No5 {
    public static void main(String[] args) {
        Komik5 komik = new Komik5(100, "Naruto", "Masashi Kishimoto");
        Games5 game = new Games5(50, "Uncharted", "Neil Druckmann");

        // Contoh penggunaan setter
        komik.setJudul("One Piece");
        komik.setPenulis("Eiichiro Oda");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}

