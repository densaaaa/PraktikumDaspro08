
package Jobsheet12;

import java.util.Scanner;

public class KubusLimas08 {

    public static int luasPersegi(int s) {
        return s * s;
    }

    public static int volumeKubus(int s) {
        return s * s * s;
    }

    public static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    public static double volumeLimasPersegi(int s, int t) {
        return (double) luasPersegi(s) * t / 3;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== PROGRAM KUBUS DAN LIMAS =====");
            System.out.println("1. Menghitung luas persegi");
            System.out.println("2. Menghitung volume kubus");
            System.out.println("3. Menghitung luas permukaan kubus");
            System.out.println("4. Menghitung volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih perhitungan: ");
            pilihan = input.nextInt();

            switch (pilihan) {
            case 1:
                System.out.print("Masukkan panjang sisi persegi: ");
                int sisiPersegi = input.nextInt();
                System.out.println("Luas persegi = " + luasPersegi(sisiPersegi));
                break;

            case 2:
                System.out.print("Masukkan panjang sisi kubus: ");
                int sisiKubus = input.nextInt();
                System.out.println("Volume kubus = " + volumeKubus(sisiKubus));
                break;

            case 3:
                System.out.print("Masukkan panjang sisi kubus: ");
                int sisiPermukaan = input.nextInt();
                System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(sisiPermukaan));
                break;

            case 4:
                System.out.print("Masukkan panjang sisi alas limas: ");
                int sisiAlas = input.nextInt();
                System.out.print("Masukkan tinggi limas: ");
                int tinggiLimas = input.nextInt();
                System.out.println("Volume limas persegi = " + volumeLimasPersegi(sisiAlas, tinggiLimas));
                break;

            case 0:
                System.out.println("Program selesai. Terima kasih!");
                break;

            default:
                System.out.println("Pilihan tidak tersedia. Silakan coba lagi.");
            }
        } while (pilihan != 0);

        input.close();
    }
}
