package Pertemuan14;

public class PengunjungCafe25 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung: ");
        for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
} 
static void daftarPengunjungMeja(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja ke-" + nomorMeja + " - Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
    System.out.println("Total (1 argumen): " + hitungTotalBelanja(15000));
System.out.println("Total (3 argumen): " + hitungTotalBelanja(15000, 20000, 12000));
System.out.println("Total (5 argumen): " + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);

        daftarPengunjungMeja(5, "Rina", "Sari");

        System.out.println("Total belanja (1 item): Rp" + hitungTotalBelanja(15000));
        System.out.println("Total belanja (3 item): Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total belanja (5 item): Rp" + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));
    }
}
