package tugas;

// Nama : Muhammad Ariel Saputra
// NPM  : 2410010133

public class MainTugas {

    public static void main(String[] args) {

        // Array kategori
        String[] kategori = {
            "Makanan",
            "Minuman",
            "Peralatan"
        };

        System.out.println("=== DAFTAR KATEGORI ===");

        for (String k : kategori) {
            System.out.println("- " + k);
        }

        System.out.println();

        Gudang gudang = new Gudang("barang.txt");

        gudang.tambahBarang(
                new Barang("Beras", 15000, 20));

        gudang.tambahBarang(
                new Barang("Gula", 18000, 15));

        gudang.tambahBarang(
                new Barang("Teh", 10000, 25));

        gudang.tambahBarang(
                new Barang("Kopi", 12000, 18));

        gudang.tambahBarang(
                new Barang("Sabun", 5000, 30));

        gudang.tampilkanSemua();

        System.out.println(
                "\nTotal Nilai Persediaan = Rp"
                + gudang.totalNilai());

        gudang.simpanKeBerkas();

        System.out.println("\n=== MEMUAT DARI BERKAS ===");

        Gudang gudangBaru =
                new Gudang("barang.txt");

        gudangBaru.muatDariBerkas();

        gudangBaru.tampilkanSemua();

        System.out.println(
                "\nTotal Nilai Persediaan = Rp"
                + gudangBaru.totalNilai());
    }
}