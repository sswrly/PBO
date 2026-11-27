public class Main {
    public static void main(String[] args) {
        Hewan kucing = new Hewan();
        kucing.nama = "Milo";
        kucing.jenis = "Kucing";
        kucing.umur = 8;
        kucing.berat = 3.5;
        kucing.kelamin = 'J';
        kucing.sudahVaksin = true;
        kucing.biayaTreatment = 75000;
        kucing.jumlahTreatment = 2;

        System.out.println("=== SISTEM TREATMENT HEWAN ===");
        kucing.tampilkanData();
        System.out.println("Boleh grooming: " + kucing.bolehGrooming());
        System.out.println("Total biaya   : Rp" + kucing.hitungTotalBiaya());
    }
}
