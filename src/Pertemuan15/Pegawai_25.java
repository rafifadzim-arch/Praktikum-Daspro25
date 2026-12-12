package Pertemuan15;

import java.util.Scanner;

public class Pegawai_25 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int terbanyak = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > terbanyak) {
                terbanyak = jamPegawai[i];
            }
        }
        return terbanyak;
    }

    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = rafif.nextInt();
        rafif.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        // Input data pegawai dan jam kerja 5 hari (validasi 0-12)
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n--- Data Pegawai ke-" + (i + 1) + " ---");
            System.out.print("Nama pegawai: ");
            namaPegawai[i] = rafif.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    int jam = rafif.nextInt();

                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            rafif.nextLine();
        }
        System.out.println("\n=== JAM KERJA TERBANYAK PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            System.out.println(namaPegawai[i] + " -> Jam terbanyak: " + jamTerbanyak + " jam");
        }

        // Rekap total jam kerja seluruh pegawai per hari & hari tertinggi
        System.out.println("\n=== REKAP JAM KERJA PER HARI ===");
        int hariTertinggi = 1;
        int totalTertinggi = -1;

        for (int j = 0; j < 5; j++) {
            int totalPerHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari += jamKerja[i][j];
            }

            System.out.println("Hari " + (j + 1) + ": " + totalPerHari + " jam");

            if (totalPerHari > totalTertinggi) {
                totalTertinggi = totalPerHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi adalah Hari " + hariTertinggi +
                " (" + totalTertinggi + " jam).");

        rafif.close();
    }
}
