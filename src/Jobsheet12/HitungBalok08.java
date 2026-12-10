package Jobsheet12;

import java.util.Scanner;

public class HitungBalok08 {

    static int hitungLuas(int pjg, int lbr) {
        int L;
        L = pjg * lbr;
        return L;
    }

    static int hitungVolume(int pjg, int lbr, int tgg) {
        int vol;
        vol = pjg * lbr * tgg;
        return vol;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang: " + L);
        vol = hitungVolume(p, L, t);
        System.out.println("Volume Balok: " + vol);

        input.close();
    }
}
