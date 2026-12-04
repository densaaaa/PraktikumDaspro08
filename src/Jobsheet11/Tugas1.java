package Jobsheet11;

import java.util.Scanner;

public class Tugas1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survei = new int[10][6];
        int totalSemua = 0;

        System.out.println("=== INPUT HASIL SURVEI (Skala 1-5) ===");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan ke-" + (j + 1) + ": ");
                    nilai = sc.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Input tidak valid! Masukkan angka 1 - 5.");
                    }
                } while (nilai < 1 || nilai > 5);

                survei[i][j] = nilai;
                totalSemua += survei[i][j];
            }
        }

        System.out.println("\n=== RATA-RATA PER RESPONDEN ===");
        for (int i = 0; i < survei.length; i++) {
            int totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            double rataResponden = totalResponden / 6.0;
            System.out.println("Rata-rata Responden ke-" + (i + 1) + ": " + rataResponden);
        }

        System.out.println("\n=== RATA-RATA PER PERTANYAAN ===");
        for (int j = 0; j < survei[0].length; j++) {
            int totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            double rataPertanyaan = totalPertanyaan / 10.0;
            System.out.println("Rata-rata Pertanyaan ke-" + (j + 1) + ": " + rataPertanyaan);
        }

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        double rataSemua = totalSemua / 60.0;
        System.out.println("Rata-rata Keseluruhan: " + rataSemua);

        sc.close();
    }
}