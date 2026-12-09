package Pertemuan14;

import java.util.Scanner;

public class BankSampah25 {
    static double[] inputSetoran(int n, Scanner rafif) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = rafif.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg%n", (i + 1), setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }

    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = rafif.nextInt();

        double[] dataSetoran = inputSetoran(n, rafif);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.printf("%nTotal berat setoran seluruh nasabah: %.2f kg%n", totalBerat);

        System.out.println("\n=== SALDO SETIAP NASABAH ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d -> Saldo: Rp%.0f%n", (i + 1), saldo);
        }

        int idxMax = nasabahTerbanyak(dataSetoran);
        System.out.printf("%nNasabah dengan setoran terbanyak: Nasabah ke-%d (%.2f kg)%n",
                (idxMax + 1), dataSetoran[idxMax]);

        rafif.close();
    }

}
