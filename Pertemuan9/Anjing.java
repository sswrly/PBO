package Pertemuan9;

public class Anjing extends Hewan {
    public Anjing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public int hitungBiaya() {
        return super.hitungBiaya() + 150000; // + vaksin rabies
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Jenis : Anjing");
    }
}
