package Jobsheet12;

import java.util.Scanner;

public class BankSampah08 {

    public static double[] inputSetoran(int n) {
        Scanner input = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DAFTAR SETORAN SAMPAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg\n", (i + 1), setoran[i]);
        }
    }

    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            return;
        }

        double[] dataSetoran = inputSetoran(n);

        tampilSetoran(dataSetoran);

        System.out.println("\n=== SALDO SETIAP NASABAH (Rp3.000/kg) ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d : Rp%,.2f\n", (i + 1), saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        System.out.printf("\nTotal Berat Setoran Seluruh Nasabah : %.2f kg\n", totalBerat);

        int indeksTertinggi = nasabahTerbanyak(dataSetoran);
        System.out.printf("Nasabah Setoran Terbanyak           : Nasabah ke-%d (indeks %d) dengan berat %.2f kg\n",
                (indeksTertinggi + 1), indeksTertinggi, dataSetoran[indeksTertinggi]);

        input.close();
    }
}