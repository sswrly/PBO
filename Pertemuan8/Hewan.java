package Pertemuan8;

// Pertemuan 8: Inheritance Basic (superclass)
public class Hewan {
    private String nama;
    private int umur; // bulan

    public Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " bulan");
    }
}
