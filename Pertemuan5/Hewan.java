package Pertemuan5;

// Pertemuan 5: Encapsulation (Concept)
public class Hewan {
    // atribut private: tidak bisa diakses langsung dari luar class
    private String nama;
    private String jenis;
    private int umur; // bulan

    // constructor
    public Hewan(String nama, String jenis, int umur) {
        this.nama = nama;
        this.jenis = jenis;
        setUmur(umur);
    }

    // getter
    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    public int getUmur() {
        return umur;
    }

    // setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    // setter dengan validasi
    public void setUmur(int umur) {
        if (umur >= 0) {
            this.umur = umur;
        } else {
            System.out.println("Umur tidak boleh negatif!");
        }
    }
}
