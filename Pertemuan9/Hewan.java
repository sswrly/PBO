package Pertemuan9;

// Pertemuan 9: Inheritance Details (Case Study)
public class Hewan {
    protected String nama;  // protected: bisa diakses subclass
    protected int umur;     // bulan

    public Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public int hitungBiaya() {
        return 50000; // biaya pemeriksaan dasar
    }

    public void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Umur  : " + umur + " bulan");
    }
}
