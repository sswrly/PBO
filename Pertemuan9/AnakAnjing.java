package Pertemuan9;

// multilevel inheritance: AnakAnjing -> Anjing -> Hewan
public class AnakAnjing extends Anjing {
    public AnakAnjing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public int hitungBiaya() {
        return super.hitungBiaya() - 30000; // potongan anak anjing
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Kategori : Anak anjing");
    }
}
