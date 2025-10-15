import java.util.ArrayList;
import java.util.List;

public class Pembeli {
    private String nama;
    private List<Barang> daftarBarang;

    public Pembeli(String nama) {
        this.nama = nama;
        this.daftarBarang = new ArrayList<>();
    }

    public void tambahBarang(Barang b) {
        daftarBarang.add(b);
    }

    public int hitungTotalHarga() {
        int total = 0;
        for (Barang b : daftarBarang) {
            total += b.hitungTotalHarga();
        }
        return total;
    }

    public void tampilkanInfo() {
        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Nama Pembeli: " + nama);
        System.out.println("\nDaftar Barang:");
        System.out.printf("%-20s %-10s %-10s %-10s%n", "Nama Barang", "Harga", "Jumlah", "Total");

        for (Barang b : daftarBarang) {
            System.out.printf("%-20s %-10d %-10d %-10d%n",
                b.getNama(), b.getHargaSatuan(), b.getJumlah(), b.hitungTotalHarga());
        }

        System.out.println("-----------------------------------------");
        System.out.println("Total Dari Harga Pembeliannya Nih: Rp " + hitungTotalHarga());
        System.out.println("=========================================\n");
    }
}
