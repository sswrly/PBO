package Pertemuan3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hewan hewan = new Hewan();

        System.out.println("=== SISTEM TREATMENT HEWAN ===");
        System.out.print("Nama hewan   : ");
        hewan.nama = input.nextLine();
        System.out.print("Jenis hewan  : ");
        hewan.jenis = input.nextLine();
        System.out.print("Umur (bulan) : ");
        hewan.umur = input.nextInt();

        int total = 0;
        int pilihan;

        // do - while untuk mengulang menu
        do {
            System.out.println("\n--- MENU TREATMENT ---");
            System.out.println("1. Grooming  (Rp75000)");
            System.out.println("2. Vaksinasi (Rp150000)");
            System.out.println("3. Periksa   (Rp100000)");
            System.out.println("0. Selesai");
            System.out.print("Pilih : ");
            pilihan = input.nextInt();

            // switch - case
            switch (pilihan) {
                case 1:
                    total += 75000;
                    System.out.println("Grooming ditambahkan.");
                    break;
                case 2:
                    total += 150000;
                    System.out.println("Vaksinasi ditambahkan.");
                    break;
                case 3:
                    total += 100000;
                    System.out.println("Periksa kesehatan ditambahkan.");
                    break;
                case 0:
                    System.out.println("Selesai memilih.");
                    break;
                default:
                    System.out.println("Pilihan tidak ada.");
            }
        } while (pilihan != 0);

        System.out.println();
        hewan.tampilkanData();
        System.out.println("Total biaya : Rp" + total);
        input.close();
    }
}
