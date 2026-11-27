package Pertemuan9;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM TREATMENT HEWAN ===");

        Kucing kucing = new Kucing("Milo", 8, true);
        kucing.tampilkanData();
        System.out.println("Total biaya : Rp" + kucing.hitungBiaya());

        System.out.println();

        Anjing anjing = new Anjing("Bruno", 24);
        anjing.tampilkanData();
        System.out.println("Total biaya : Rp" + anjing.hitungBiaya());

        System.out.println();

        AnakAnjing anak = new AnakAnjing("Coco", 4);
        anak.tampilkanData();
        System.out.println("Total biaya : Rp" + anak.hitungBiaya());
    }
}
