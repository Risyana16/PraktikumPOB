
package Tugas7;

class Mobil {
    String merk = "Toyota";

    void jalan() {
        System.out.println("Mobil " + merk + " sedang berjalan");
    }
}
public class No1 {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil(); 
        
   
        mobil1.jalan();
    }
            
    
}
