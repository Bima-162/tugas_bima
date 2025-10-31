import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        WahanaService service = new WahanaService();

        System.out.println("=== Sistem Pemesanan Tiket Wahana ===");
        System.out.print("Masukkan nama pemesan: ");
        String nama = input.nextLine();

        service.tampilkanMenu();
        int pilihan = input.nextInt();
        Wahana wahana = service.pilihWahana(pilihan);

        if (wahana == null) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();

        Pemesanan p = new Pemesanan(nama, wahana, jumlah);
        p.tampilkanDetail();
    }
}
