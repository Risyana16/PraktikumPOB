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
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Komik] Judul: " + judul + " | Penulis: " + penulis);
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public void getInfoProduk() {
        System.out.println("[Games] Judul: " + judul + " | Penulis: " + penulis);
    }
}

public class No5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Valo", "Riot Games");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}
