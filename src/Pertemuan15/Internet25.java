package Pertemuan15;
import java.util.Scanner;

public class Internet25 {
    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = rafif.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
    }
}


            