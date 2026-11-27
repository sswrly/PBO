package Pertemuan7;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM TREATMENT HEWAN ===");

        // variabel hewan1 ada di stack, object-nya ada di heap
        Hewan hewan1 = new Hewan("Milo", "Grooming");
        Hewan hewan2 = new Hewan("Bruno", "Vaksinasi");
        hewan1.tampilkanData();
        hewan2.tampilkanData();
        System.out.println("Jumlah object dibuat : " + Hewan.getJumlahHewan());

        System.out.println("\n-- Dua reference, satu object --");
        Hewan referensi = hewan1;
        referensi.setNama("Miko");
        System.out.println("hewan1    : " + hewan1.getNama());
        System.out.println("referensi : " + referensi.getNama());
        System.out.println("Sama object? " + (hewan1 == referensi));

        System.out.println("\n-- Menghapus reference --");
        hewan2 = null; // object Bruno tidak punya reference lagi
        System.out.println("hewan2 : " + hewan2);

        // meminta Garbage Collector (JVM tidak menjamin langsung jalan)
        System.gc();

        Runtime runtime = Runtime.getRuntime();
        long terpakai = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Memori terpakai : " + terpakai / 1024 + " KB");
    }
}
