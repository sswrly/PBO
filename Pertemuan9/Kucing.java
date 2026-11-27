package Pertemuan9;

public class Kucing extends Hewan {
    private boolean buluPanjang;

    public Kucing(String nama, int umur, boolean buluPanjang) {
        super(nama, umur);
        this.buluPanjang = buluPanjang;
    }

    // method overriding
    @Override
    public int hitungBiaya() {
        int biaya = super.hitungBiaya() + 75000; // + grooming
        if (buluPanjang) {
            biaya += 25000;
        }
        return biaya;
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Jenis : Kucing");
        System.out.println("Bulu panjang : " + (buluPanjang ? "Ya" : "Tidak"));
    }
}
