package Pertemuan6;

// Pertemuan 6: Implementasi Encapsulation dalam studi kasus
public class Transaksi {
    private Hewan hewan;
    private Treatment treatment;
    private int uangDibayar; // hanya berubah lewat method bayar()

    public Transaksi(Hewan hewan, Treatment treatment) {
        this.hewan = hewan;
        this.treatment = treatment;
    }

    public boolean bayar(int uang) {
        if (uang < treatment.getHarga()) {
            return false;
        }
        uangDibayar = uang;
        return true;
    }

    private int hitungKembalian() {
        return uangDibayar - treatment.getHarga();
    }

    public void cetakStruk() {
        System.out.println("\n===== STRUK TREATMENT =====");
        System.out.println("Pemilik   : " + hewan.getPemilik().getNama());
        System.out.println("No HP     : " + hewan.getPemilik().getNoHp());
        System.out.println("Hewan     : " + hewan.getNama() + " (" + hewan.getJenis() + ")");
        System.out.println("Treatment : " + treatment.getNamaTreatment());
        System.out.println("Biaya     : Rp" + treatment.getHarga());
        System.out.println("Dibayar   : Rp" + uangDibayar);
        System.out.println("Kembalian : Rp" + hitungKembalian());
    }
}
