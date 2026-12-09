package Pertemuan14;

import java.util.Scanner;

public class HitungBalok25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;
        System.out.println("Masukan Panjang: ");
        p = input.nextInt();

        System.out.println("Masukan Lebar: ");
        l = input.nextInt();

        System.out.println("Masukan Tinggi: ");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas Persegi Adalah " + L);
        vol = p * l * t;
        System.out.println("Volume Balok Adalah " + vol);

        input.close();
    }
}
