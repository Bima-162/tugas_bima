import java.util.Scanner;

public class PemesananTiketWahana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nama, wahana;
        int jumlah;
        double harga = 0, total;

        System.out.println("=== Sistem Pemesanan Tiket Wahana ===");
        System.out.print("Masukkan nama pemesan: ");
        nama = input.nextLine();

        System.out.println("Pilih Wahana:");
        System.out.println("1. Roller Coaster - Rp50000");
        System.out.println("2. Rumah Hantu - Rp40000");
        System.out.println("3. Bianglala - Rp30000");
        System.out.print("Pilihan Anda: ");
        int pilihan = input.nextInt();

        if (pilihan == 1) {
            wahana = "Roller Coaster";
            harga = 50000;
        } else if (pilihan == 2) {
            wahana = "Rumah Hantu";
            harga = 40000;
        } else if (pilihan == 3) {
            wahana = "Bianglala";
            harga = 30000;
        } else {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Masukkan jumlah tiket: ");
        jumlah = input.nextInt();

        total = harga * jumlah;

        System.out.println("\n=== Detail Pemesanan ===");
        System.out.println("Nama Pemesan : " + nama);
        System.out.println("Wahana       : " + wahana);
        System.out.println("Jumlah Tiket : " + jumlah);
        System.out.println("Total Bayar  : Rp" + total);
        System.out.println("Terima kasih sudah memesan!");
        System.out.println("bima dongo");
    }
}
