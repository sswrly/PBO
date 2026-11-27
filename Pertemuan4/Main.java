package Pertemuan4;

import java.util.Scanner;

public class Main {
    // static function dengan parameter
    static int hargaTreatment(int pilihan) {
        switch (pilihan) {
            case 1:
                return 75000;
            case 2:
                return 150000;
            case 3:
                return 100000;
            default:
                return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hewan hewan = new Hewan();

        System.out.println("=== SISTEM TREATMENT HEWAN ===");
        System.out.print("Nama hewan  : ");
        String nama = input.nextLine();
        System.out.print("Jenis hewan : ");
        String jenis = input.nextLine();
        hewan.isiData(nama, jenis);

        System.out.println("1. Grooming  2. Vaksinasi  3. Periksa");
        System.out.print("Pilih treatment : ");
        int pilihan = input.nextInt();
        System.out.print("Jumlah          : ");
        int jumlah = input.nextInt();

        int harga = hargaTreatment(pilihan);
        if (harga == 0 || jumlah <= 0) {
            System.out.println("Input tidak valid.");
            input.close();
            return;
        }

        int total;
        if (jumlah >= 3) {
            total = hewan.hitungBiaya(harga, jumlah, 25000);
        } else {
            total = hewan.hitungBiaya(harga, jumlah);
        }

        System.out.println();
        hewan.tampilkanData();
        System.out.println("Total biaya : Rp" + total);
        input.close();
    }
}
