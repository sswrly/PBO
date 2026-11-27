package Pertemuan7;

// Pertemuan 7: Memory Management
public class Hewan {
    // static: hanya satu, dipakai bersama semua object
    private static int jumlahHewan = 0;

    private final int id;  // final: tidak bisa diubah lagi
    private String nama;   // atribut object disimpan di heap
    private String treatment;

    public Hewan(String nama, String treatment) {
        jumlahHewan++;
        this.id = jumlahHewan;
        this.nama = nama;
        this.treatment = treatment;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public static int getJumlahHewan() {
        return jumlahHewan;
    }

    public void tampilkanData() {
        System.out.println("ID " + id + " | " + nama + " | " + treatment);
    }
}
