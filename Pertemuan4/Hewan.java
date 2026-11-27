package Pertemuan4;

// Pertemuan 4: Function and Parameter
public class Hewan {
    String nama;
    String jenis;

    // method dengan parameter
    void isiData(String namaHewan, String jenisHewan) {
        nama = namaHewan;
        jenis = jenisHewan;
    }

    void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }

    // function dengan parameter dan return value
    int hitungBiaya(int harga, int jumlah) {
        return harga * jumlah;
    }

    // method overloading: nama sama, parameter berbeda
    int hitungBiaya(int harga, int jumlah, int diskon) {
        return hitungBiaya(harga, jumlah) - diskon;
    }
}
