
package Tuagas10;

class Kendaraan{
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }
     public void informasi(){
         System.out.println("Model kendaraan : "+ model);
     }
}

class Mobil extends Kendaraan{
    public String nama;
    public String jenis;

    public Mobil(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Mobil");        
        System.out.println("Model : "+model);        
        System.out.println("Nama : "+nama);        
        System.out.println("Jenis : "+jenis);        
    }
}

class Pesawat extends Kendaraan{
    public String nama;
    public String jenis;

    public Pesawat(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Pesawat");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

class KapalLaut extends Kendaraan{
    public String nama;
    public String jenis;

    public KapalLaut(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Kapal Laut");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
    
    
}




public class No7 {
    public static void main(String[] args) {
        Mobil m = new Mobil("toyota","supra", "hybird");
        m.informasi();
        System.out.println("");
        Pesawat p = new Pesawat("jet","multiperan ","F-35" );
        p.informasi();
        System.out.println("");
        KapalLaut k = new KapalLaut("KRI sriwijaya","perang","induk");
        k.informasi();
        
    }
}
