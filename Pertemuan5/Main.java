package Pertemuan5;

public class Main {
    public static void main(String[] args) {
        Hewan hewan = new Hewan("Milo", "Kucing", 8);

        System.out.println("=== SISTEM TREATMENT HEWAN ===");
        System.out.println("Nama  : " + hewan.getNama());
        System.out.println("Jenis : " + hewan.getJenis());
        System.out.println("Umur  : " + hewan.getUmur() + " bulan");

        System.out.println("\n-- Mengubah data lewat setter --");
        hewan.setNama("Miko");
        hewan.setUmur(-5); // ditolak
        hewan.setUmur(9);  // diterima

        System.out.println("Nama  : " + hewan.getNama());
        System.out.println("Umur  : " + hewan.getUmur() + " bulan");
    }
}
