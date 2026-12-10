
package Tugas9;
class Hewan {
    protected String kategori;
    protected String contoh;

    public Hewan(String kategori, String contoh) {
        this.kategori = kategori;
        this.contoh = contoh;
    }

    public String getKategori() {
        return kategori;
    }

    public String getContoh() {
        return contoh;
    }
}

class HewanBerkakiDua extends Hewan {
    public HewanBerkakiDua() {
        super("hewan berkaki dua", "kangguru, ayam, bebek, dll");
    }
}

class HewanBerkakiEnam extends Hewan {
    public HewanBerkakiEnam() {
        super("hewan berkaki enam", "capung, nyamuk, kupu-kupu, dll");
    }
}

class HewanBerkakiEmpat extends Hewan {
    public HewanBerkakiEmpat() {
        super("hewan berkaki empat", "kucing, anjing, kuda, dll");
    }
}

class HewanBerkakiDelapan extends Hewan {
    public HewanBerkakiDelapan() {
        super("hewan berkaki delapan", "kepiting, belalang, laba-laba, dll");
    }
}

public class No1 {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftarHewan) {
            System.out.println("- " + h.getKategori());
        }

        System.out.println("Contoh hewan:");
        for (Hewan h : daftarHewan) {
            System.out.println("- " + h.getKategori() + ": " + h.getContoh());
        }
    }
}
