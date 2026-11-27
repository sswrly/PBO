package Pertemuan8;

public class Anjing extends Hewan {
    public Anjing(String nama, int umur) {
        super(nama, umur);
    }

    public void vaksinRabies() {
        System.out.println(getNama() + " divaksin rabies. Biaya Rp150000");
    }
}
