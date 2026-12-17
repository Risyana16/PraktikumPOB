
package Tuagas10;

interface DataUniversitas{
    void info();
}

class Universitas implements DataUniversitas{

    @Override
    public void info() {
        System.out.println("Data Universitas Cianjur");
        System.out.println("Nama Universitas : Universitas Suryakancana");
        System.out.println("Alamat           : Pasir Gede");
        System.out.println("Telepon          : 08123-3210-3123");
        System.out.println("Provinsi         : Jawa Barat");
        System.out.println("Negara           : Indonesia");
    }
    
}

public class No2 {
    public static void main(String[] args) {
        Universitas univ = new Universitas();
        univ.info();
      
    }
}
