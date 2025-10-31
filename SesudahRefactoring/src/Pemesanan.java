public class Pemesanan {
    private String namaPemesan;
    private Wahana wahana;
    private int jumlahTiket;

    public Pemesanan(String namaPemesan, Wahana wahana, int jumlahTiket) {
        this.namaPemesan = namaPemesan;
        this.wahana = wahana;
        this.jumlahTiket = jumlahTiket;
    }

    public double hitungTotal() {
        return wahana.getHarga() * jumlahTiket;
    }

    public void tampilkanDetail() {
        System.out.println("\n=== Detail Pemesanan ===");
        System.out.println("Nama Pemesan : " + namaPemesan);
        System.out.println("Wahana       : " + wahana.getNama());
        System.out.println("Jumlah Tiket : " + jumlahTiket);
        System.out.println("Total Bayar  : Rp" + hitungTotal());
        System.out.println("Terima kasih sudah memesan!");
    }
}
