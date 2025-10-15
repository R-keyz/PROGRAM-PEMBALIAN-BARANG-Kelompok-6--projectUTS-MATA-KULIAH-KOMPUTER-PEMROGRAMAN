import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pembeli: ");
        String namaPembeli = input.nextLine();
        Pembeli pembeli = new Pembeli(namaPembeli);

        String ulang;
        do {
            System.out.print("\nMasukkan nama barang: ");
            String namaBarang = input.nextLine();

            System.out.print("Masukkan harga satuan: ");
            int harga = input.nextInt();

            System.out.print("Masukkan jumlah barang: ");
            int jumlah = input.nextInt();
            input.nextLine(); 

            Barang barang = new Barang(namaBarang, harga, jumlah);
            pembeli.tambahBarang(barang);

            System.out.print("Apakah ingin menambah barang lagi? (ya/tidak): ");
            ulang = input.nextLine().toLowerCase();

        } while (ulang.equals("ya"));

        pembeli.tampilkanInfo();

        input.close();
    }
}
