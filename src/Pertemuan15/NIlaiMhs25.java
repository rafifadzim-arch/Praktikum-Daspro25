package Pertemuan15;
import java.util.Scanner;

public class NIlaiMhs25 {
    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner rafif = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            jumlahMahasiswa++;
            System.out.println("\n--- Data Mahasiswa ke-" + jumlahMahasiswa + " ---");

            System.out.print("Nama mahasiswa: ");
            String nama = rafif.nextLine();

            double kuis, uts, uas;
            while (true) {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = rafif.nextDouble();
                if (kuis >= 0 && kuis <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            while (true) {
                System.out.print("Nilai UTS (0-100): ");
                uts = rafif.nextDouble();
                if (uts >= 0 && uts <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            while (true) {
                System.out.print("Nilai UAS (0-100): ");
                uas = rafif.nextDouble();
                if (uas >= 0 && uas <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                while (true) {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    double nilaiTugas = rafif.nextDouble();
                    if (nilaiTugas >= 0 && nilaiTugas <= 100) {
                        tugas[i] = nilaiTugas;
                        totalTugas += nilaiTugas;
                        break;
                    } else {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                }
            }
            rafif.nextLine();

            double rataTugas = totalTugas / 5.0;
            double na = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
            String status = tentukanStatus(na);

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("Nama: " + nama + " | NA: " + String.format("%.2f", na) + " | Status: " + status);

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = rafif.nextLine().trim();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP AKHIR ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        rafif.close();
    }
}
   