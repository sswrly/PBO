package Pertemuan8;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM TREATMENT HEWAN ===");

        Kucing kucing = new Kucing("Milo", 8);
        kucing.tampilkanData(); // method warisan
        kucing.grooming();      // method milik Kucing

        System.out.println();

        Anjing anjing = new Anjing("Bruno", 14);
        anjing.tampilkanData();
        anjing.vaksinRabies();
    }
}
