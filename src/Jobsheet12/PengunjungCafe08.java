
package Jobsheet12;

public class PengunjungCafe08 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");

        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }

        System.out.println();
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");

        daftarPengunjung(2, "Andi");

        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");
    }
}
