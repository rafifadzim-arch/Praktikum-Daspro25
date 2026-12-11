package Pertemuan15;
import java.util.Scanner;

public class Pegawai_25 {
    public static void main(String[] args) {
    
    Scanner rafif = new Scanner(System.in);

    System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = rafif.nextInt();
        rafif.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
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
    }
}
