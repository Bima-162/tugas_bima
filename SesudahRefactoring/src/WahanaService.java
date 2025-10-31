public class WahanaService {
    public Wahana pilihWahana(int pilihan) {
        switch (pilihan) {
            case 1: return new Wahana("Roller Coaster", 50000);
            case 2: return new Wahana("Rumah Hantu", 40000);
            case 3: return new Wahana("Bianglala", 30000);
            default: return null;
        }
    }

    public void tampilkanMenu() {
        System.out.println("Pilih Wahana:");
        System.out.println("1. Roller Coaster - Rp50000");
        System.out.println("2. Rumah Hantu - Rp40000");
        System.out.println("3. Bianglala - Rp30000");
        System.out.print("Pilihan Anda: ");
    }
}
