package Pertemuan6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM TREATMENT HEWAN ===");
        System.out.print("Nama pemilik : ");
        String namaPemilik = input.nextLine();
        System.out.print("No HP        : ");
        String noHp = input.nextLine();
        System.out.print("Nama hewan   : ");
        String namaHewan = input.nextLine();
        System.out.print("Jenis hewan  : ");
        String jenis = input.nextLine();

        Pemilik pemilik = new Pemilik(namaPemilik, noHp);
        Hewan hewan = new Hewan(namaHewan, jenis, pemilik);

        System.out.println("1. Grooming  2. Vaksinasi  3. Periksa");
        System.out.print("Pilih treatment : ");
        int pilihan = input.nextInt();

        Treatment treatment;
        if (pilihan == 1) {
            treatment = new Treatment("Grooming", 75000);
        } else if (pilihan == 2) {
            treatment = new Treatment("Vaksinasi", 150000);
        } else if (pilihan == 3) {
            treatment = new Treatment("Periksa Kesehatan", 100000);
        } else {
            System.out.println("Pilihan tidak ada.");
            input.close();
            return;
        }

        Transaksi transaksi = new Transaksi(hewan, treatment);
        System.out.println("Biaya : Rp" + treatment.getHarga());
        System.out.print("Uang dibayar : ");
        while (!transaksi.bayar(input.nextInt())) {
            System.out.print("Uang kurang, masukkan lagi : ");
        }
        transaksi.cetakStruk();
    input.close();
    }
}

