package Pertemuan14;

import java.util.Scanner;

public class Kafe25 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan Pilih Menu Yang Anda Inginkan.");
    }

    public static int hitungTotalHarga25(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };
        if (pilihanMenu < 1 || pilihanMenu > hargaItems.length) {
            System.out.println("Menu tidak tersedia");
            return 0;
        }
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return  hargaTotal;
    }

    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = rafif.nextLine();

        System.out.print("Apakah member (y/n)? ");
        String statusInput = rafif.next();
        boolean isMember = statusInput.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung (0-23): ");
        int jamKunjung = rafif.nextInt();

        Menu(nama, isMember, jamKunjung);

        System.out.print("\nBerapa jenis menu yang ingin Anda pesan? ");
        int jumlahJenis = rafif.nextInt();

        int totalBayar = 0;
        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.print("Masukkan nomor menu ke-" + i + ": ");
        int pilihanMenu = rafif.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = rafif.nextInt();

        totalBayar += hitungTotalHarga25(pilihanMenu, banyakItem);
        }

        System.out.println("Total keseluruhan pesanan Anda: Rp" + totalBayar);
        rafif.close();

    }
}