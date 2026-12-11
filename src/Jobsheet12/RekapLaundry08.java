package Jobsheet12;

import java.util.Scanner;

public class RekapLaundry08 {

    static String[] namaLayanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
    static int[] hargaPerKg = { 6000, 8000, 5000, 12000 };
    static String[] namaHari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

    public static void inputData(int[][] data) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan: " + namaLayanan[i] + " (Rp" + hargaPerKg[i] + "/kg)");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari " + namaHari[j] + " : ");
                data[i][j] = input.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data) {
        System.out.println("\n=======================================================================================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf("%-9s", hari);
        }
        System.out.println("\n---------------------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%,-9d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-9d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=======================================================================================");
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void tampilLayananTertinggi(int[][] data) {
        int idxMax = 0;
        int beratMax = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > beratMax) {
                beratMax = totalSekarang;
                idxMax = i;
            }
        }

        System.out.println("\n=== LAYANAN BERAT TERTINGGI ===");
        System.out.println("Layanan : " + namaLayanan[idxMax]);
        System.out.println("Total   : " + beratMax + " kg");
    }

    public static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int totalMax = 0;

        for (int i = 0; i < data.length; i++) {
            totalMax += data[i][0];
        }

        for (int j = 1; j < data[0].length; j++) {
            int totalHariIni = 0;
            for (int i = 0; i < data.length; i++) {
                totalHariIni += data[i][j];
            }
            if (totalHariIni > totalMax) {
                totalMax = totalHariIni;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    public static void tampilPendapatan(int[][] data) {
        long totalPendapatanSemua = 0;

        System.out.println("\n=== REKAP PENDAPATAN SELAMA 6 HARI ===");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) totalBerat * hargaPerKg[i];
            totalPendapatanSemua += pendapatanLayanan;

            System.out.printf("%-15s : %3d kg x Rp%,6d = Rp%,10d\n", namaLayanan[i], totalBerat, hargaPerKg[i],
                    pendapatanLayanan);
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("Total Pendapatan Keseluruhan     : Rp%,10d\n", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        int[][] dataCucian = new int[4][6];

        inputData(dataCucian);

        tampilTabel(dataCucian);

        tampilLayananTertinggi(dataCucian);

        int idxSibuk = hariTersibuk(dataCucian);
        int totalBeratHariSibuk = 0;
        for (int i = 0; i < dataCucian.length; i++) {
            totalBeratHariSibuk += dataCucian[i][idxSibuk];
        }
        System.out.println("\n=== HARI TERSIBUK ===");
        System.out.println("Hari Tersibuk : " + namaHari[idxSibuk] + " (indeks " + idxSibuk + ") dengan total "
                + totalBeratHariSibuk + " kg");

        tampilPendapatan(dataCucian);
    }
}
