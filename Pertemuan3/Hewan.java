package Pertemuan3;

// Pertemuan 3: Control Statement
public class Hewan {
    String nama;
    String jenis;
    int umur; // bulan

    void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println("Umur  : " + umur + " bulan");

        // if - else
        if (umur < 12) {
            System.out.println("Kategori : Anak");
        } else {
            System.out.println("Kategori : Dewasa");
        }
    }
}
