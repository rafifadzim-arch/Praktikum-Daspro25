package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner25 {
    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.print("Masukkan Nama: ");
            nama = rafif.nextLine();
            System.out.print("Masukkan baris: ");
            baris = rafif.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = rafif.nextInt();
            rafif.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = rafif.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
}