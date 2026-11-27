package Pertemuan8;

// subclass: mewarisi class Hewan
public class Kucing extends Hewan {
    public Kucing(String nama, int umur) {
        super(nama, umur); // memanggil constructor superclass
    }

    public void grooming() {
        System.out.println(getNama() + " sedang grooming. Biaya Rp75000");
    }
}
