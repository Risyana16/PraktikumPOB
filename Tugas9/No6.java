package Tugas9;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul + ", Penulis: " + penulis);
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Komik] " + judul + " - " + penulis + " (" + jumlahHalaman + " halaman)");
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Games] " + judul + " - " + penulis + " (" + waktuMain + " jam)");
    }
}

public class No6 {
    public static void main(String[] args) {
        Komik K = new Komik(200, "One Piece", "Eiichiro Oda");
        Games games = new Games(80, "Moba Legens", "Montonn");

        K.getInfoProduk();
        games.getInfoProduk();
    }
}
