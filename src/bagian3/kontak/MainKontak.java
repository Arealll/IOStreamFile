package bagian3.kontak;

public class MainKontak {
//sudah dikerjakan tugasmandiri3
    public static void main(String[] args) {

        BukuKontak buku = new BukuKontak("kontak.txt");

        buku.tambahKontak(
                new Kontak(
                        "Andi",
                        "0811111",
                        "andi@gmail.com"));

        buku.tambahKontak(
                new Kontak(
                        "Budi",
                        "0822222",
                        "budi@gmail.com"));

        buku.tambahKontak(
                new Kontak(
                        "Citra",
                        "0833333",
                        "citra@gmail.com"));

        System.out.println("=== DATA AWAL ===");
        buku.tampilkanSemua();

        buku.simpanKeBerkas();

        System.out.println("\n=== CARI KONTAK ===");
        buku.cariKontak("Budi");

        System.out.println("\n=== HAPUS KONTAK ===");
        buku.hapusKontak("Andi");

        System.out.println("\n=== DATA SETELAH DIHAPUS ===");
        buku.tampilkanSemua();

        System.out.println("\n=== MUAT DARI BERKAS ===");

        BukuKontak bukuLain = new BukuKontak("kontak.txt");

        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();

        System.out.println(
                "Jumlah kontak: "
                + bukuLain.jumlahKontak());
    }
}