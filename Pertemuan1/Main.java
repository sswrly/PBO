public class Main {
    public static void main(String[] args) {
        // Membuat object dari class Hewan
        Hewan hewan1 = new Hewan();
        hewan1.nama = "Milo";
        hewan1.jenis = "Kucing";
        hewan1.treatment = "Grooming";

        Hewan hewan2 = new Hewan();
        hewan2.nama = "Bruno";
        hewan2.jenis = "Anjing";
        hewan2.treatment = "Vaksinasi";

        System.out.println("=== SISTEM TREATMENT HEWAN ===");
        System.out.println("Nama      : " + hewan1.nama);
        System.out.println("Jenis     : " + hewan1.jenis);
        System.out.println("Treatment : " + hewan1.treatment);
        System.out.println();
        System.out.println("Nama      : " + hewan2.nama);
        System.out.println("Jenis     : " + hewan2.jenis);
        System.out.println("Treatment : " + hewan2.treatment);
    }
}
