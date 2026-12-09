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
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon += (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon += (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += (total * 10) / 100;
        }

        return diskon;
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
        rafif.nextLine(); // membersihkan sisa newline setelah nextInt()
        System.out.print("Masukkan kode promo: ");
        String kodePromo = rafif.nextLine();

        int besarDiskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalHarusDibayar = totalBayar - besarDiskon;

        System.out.println("Total harga: Rp" + totalBayar);
        System.out.println("Besar diskon: Rp" + besarDiskon);
        System.out.println("Total yang harus dibayar: Rp" + totalHarusDibayar);

        rafif.close();

    }
}