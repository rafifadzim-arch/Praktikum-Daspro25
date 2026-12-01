package Pertemuan13;

import java.util.Scanner;

public class SIAKAD25 {
    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);

        System.out.print("Masukan Jumlah Mahasiswa: ");
        int jmlMahasiswa = rafif.nextInt();
        System.out.print("Masukan Jumlah Mata Kuliah: ");
        int jmlMatkul = rafif.nextInt();

        int[][] nilai = new int[jmlMahasiswa][jmlMatkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input Nilai Mahasiswa Ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai Mata Kuliah" + (j + 1) + ":");
                nilai[i][j] = rafif.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai Rata-rata: " + (totalPerSiswa / nilai[i].length));
        }
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    }
}
