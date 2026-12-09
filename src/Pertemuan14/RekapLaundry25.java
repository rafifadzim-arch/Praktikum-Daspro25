package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry25 {
    static String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

    static void inputData(Scanner sc, int[][] data, String[] layanan) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);
        for (int i = 1; i < layanan.length; i++) {
            int t = totalPerLayanan(data, i);
            if (t > maxTotal) {
                maxTotal = t;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan berat tertinggi: " + layanan[idxMax] + " (" + maxTotal + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s: Rp%d (%d kg)%n", layanan[i], pendapatan, berat);
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);
        String[] layanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
        int[] hargaPerKg = { 6000, 8000, 5000, 12000 };
        int[][] data = {
                { 12, 15, 10, 18, 20, 25 },
                { 20, 18, 22, 15, 30, 35 },
                { 8, 5, 10, 7, 6, 12 },
                { 3, 6, 2, 5, 8, 10 }
        };
        System.out.print("Ingin input ulang data secara manual? (y/n): ");
        String jawab = rafif.next();
        if (jawab.equalsIgnoreCase("y")) {
            inputData(rafif, data, layanan);
        }

        tampilTabel(data, layanan, hargaPerKg);
        tampilLayananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        tampilPendapatan(data, layanan, hargaPerKg);
        rafif.close();
    }
}
