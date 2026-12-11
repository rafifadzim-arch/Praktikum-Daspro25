package Pertemuan15;

import java.util.Scanner;

public class Internet25 {
    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);

        System.out.print("Masukkan rata-rata (Mbps): ");
        double rataRata = rafif.nextDouble();

        String status = tentukanStatus(rataRata);
        System.out.println("Status koneksi: " + status);

        rafif.close();
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
       
    }
    }
}
