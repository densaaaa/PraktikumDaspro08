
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

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan;

        luasPermukaan = 2 * (hitungLuas(p, l)
                + hitungLuas(p, t)
                + hitungLuas(l, t));

        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, vol, luasPermukaan;

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nBalok ke-" + i);

            System.out.print("Masukkan panjang: ");
            p = input.nextInt();

            System.out.print("Masukkan lebar: ");
            l = input.nextInt();

            System.out.print("Masukkan tinggi: ");
            t = input.nextInt();

            luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
            vol = hitungVolume(p, l, t);

            System.out.println("Luas Permukaan Balok: " + luasPermukaan);
            System.out.println("Volume Balok: " + vol);
        }

        input.close();
    }
}
