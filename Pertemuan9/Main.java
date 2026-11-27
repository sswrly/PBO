package Pertemuan9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== SISTEM TREATMENT HEWAN ===");

            System.out.print("Nama kucing: ");
            String namaKucing = scanner.nextLine();
            int umurKucing = bacaUmur(scanner, "kucing");
            boolean buluPanjang = bacaYaTidak(scanner, "Bulu kucing panjang?");

            System.out.print("Nama anjing: ");
            String namaAnjing = scanner.nextLine();
            int umurAnjing = bacaUmur(scanner, "anjing");

            System.out.print("Nama anak anjing: ");
            String namaAnakAnjing = scanner.nextLine();
            int umurAnakAnjing = bacaUmur(scanner, "anak anjing");

            Kucing kucing = new Kucing(namaKucing, umurKucing, buluPanjang);
            kucing.tampilkanData();
            System.out.println("Total biaya : Rp" + kucing.hitungBiaya());

            System.out.println();

            Anjing anjing = new Anjing(namaAnjing, umurAnjing);
            anjing.tampilkanData();
            System.out.println("Total biaya : Rp" + anjing.hitungBiaya());

            System.out.println();

            AnakAnjing anak = new AnakAnjing(namaAnakAnjing, umurAnakAnjing);
            anak.tampilkanData();
            System.out.println("Total biaya : Rp" + anak.hitungBiaya());
        }
    }

    private static int bacaUmur(Scanner scanner, String jenisHewan) {
        while (true) {
            System.out.print("Umur " + jenisHewan + " (bulan): ");
            try {
                int umur = Integer.parseInt(scanner.nextLine().trim());
                if (umur >= 0) {
                    return umur;
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan umur berupa bilangan bulat non-negatif.");
                continue;
            }
            System.out.println("Umur tidak boleh negatif.");
        }
    }

    private static boolean bacaYaTidak(Scanner scanner, String pertanyaan) {
        while (true) {
            System.out.print(pertanyaan + " (ya/tidak): ");
            String jawaban = scanner.nextLine().trim();
            if (jawaban.equalsIgnoreCase("ya")) {
                return true;
            }
            if (jawaban.equalsIgnoreCase("tidak")) {
                return false;
            }
            System.out.println("Jawab dengan ya atau tidak.");
        }
    }
}
