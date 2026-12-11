package Jobsheet12;

import java.util.Scanner;

public class RekapLaundry08 {

    public static void inputMasterLayanan(Scanner input, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== INPUT DATA MASTER LAYANAN ===");
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            namaLayanan[i] = input.nextLine();
            System.out.print("Harga per kg (" + namaLayanan[i] + ") : ");
            hargaPerKg[i] = input.nextInt();
            input.nextLine();
        }
    }

    public static void inputData(Scanner input, int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan: " + namaLayanan[i] + " (Rp" + hargaPerKg[i] + "/kg)");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " : ");
                data[i][j] = input.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        int jumlahHari = data[0].length;
        System.out.println("\n=======================================================================================");
        System.out.printf("%-18s %-14s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }
        System.out.println("\n---------------------------------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%,-11d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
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

    public static void tampilLayananTertinggi(int[][] data, String[] namaLayanan) {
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

    public static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        long totalPendapatanSemua = 0;
        int jumlahHari = data[0].length;

        System.out.println("\n=== REKAP PENDAPATAN SELAMA " + jumlahHari + " HARI ===");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) totalBerat * hargaPerKg[i];
            totalPendapatanSemua += pendapatanLayanan;

            System.out.printf("%-18s : %3d kg x Rp%,7d = Rp%,11d\n", namaLayanan[i], totalBerat, hargaPerKg[i],
                    pendapatanLayanan);
        }
        System.out.println("-----------------------------------------------------------");
        System.out.printf("Total Pendapatan Keseluruhan        : Rp%,11d\n", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan : ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Masukkan jumlah hari    : ");
        int jumlahHari = input.nextInt();
        input.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan jumlah hari harus lebih dari 0.");
            input.close();
            return;
        }

        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];

        inputMasterLayanan(input, namaLayanan, hargaPerKg);
        inputData(input, dataCucian, namaLayanan, hargaPerKg);
        tampilTabel(dataCucian, namaLayanan, hargaPerKg);
        tampilLayananTertinggi(dataCucian, namaLayanan);

        int idxSibuk = hariTersibuk(dataCucian);
        int totalBeratHariSibuk = 0;
        for (int i = 0; i < dataCucian.length; i++) {
            totalBeratHariSibuk += dataCucian[i][idxSibuk];
        }
        System.out.println("\n=== HARI TERSIBUK ===");
        System.out.println("Hari Tersibuk : Hari ke-" + (idxSibuk + 1) + " (indeks " + idxSibuk + ") dengan total "
                + totalBeratHariSibuk + " kg");

        tampilPendapatan(dataCucian, namaLayanan, hargaPerKg);

        input.close();
    }
}