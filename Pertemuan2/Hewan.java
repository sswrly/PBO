// Pertemuan 2: Data Type, Variable, Method, Expression
public class Hewan {
    String nama;
    String jenis;
    int umur;                // bulan
    double berat;            // kg
    char kelamin;            // J = jantan, B = betina
    boolean sudahVaksin;
    int biayaTreatment;
    int jumlahTreatment;

    // method tanpa return value
    void tampilkanData() {
        System.out.println("Nama          : " + nama);
        System.out.println("Jenis         : " + jenis);
        System.out.println("Umur          : " + umur + " bulan");
        System.out.println("Berat         : " + berat + " kg");
        System.out.println("Kelamin       : " + kelamin);
        System.out.println("Sudah vaksin  : " + sudahVaksin);
    }

    // method dengan return value dan expression aritmatika
    int hitungTotalBiaya() {
        return biayaTreatment * jumlahTreatment;
    }

    // expression relasional dan logika
    boolean bolehGrooming() {
        return umur >= 3 && sudahVaksin;
    }
}
