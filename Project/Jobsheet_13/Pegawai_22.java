import java.util.Scanner;

public class Pegawai_22 {

// Mencari jam kerja terbanyak dalam sehari
    public static int cariJamTerbanyak(int[] jamKerja) {

        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {

            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

// Function menentukan status lembur
    public static String tentukanStatusLembur(int totalJam) {

        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

// Input jumlah pegawai
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();

        // Array untuk menyimpan nama pegawai
        String[] nama = new String[jumlahPegawai];

        // Array 2 dimensi untuk menyimpan jam kerja
        int[][] jamKerja = new int[jumlahPegawai][5];

        // Array untuk menyimpan total jam kerja setiap hari
        int[] totalPerHari = new int[5];

        // Input data pegawai
        for (int i = 0; i < jumlahPegawai; i++) {

            System.out.println("\nPegawai ke-" + (i + 1));

            System.out.print("Nama pegawai: ");
            nama[i] = sc.next();

            // Input jam kerja selama 5 hari
            for (int j = 0; j < 5; j++) {

                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                int jam = sc.nextInt();

                // Validasi jam kerja 0 sampai 12
                while (jam < 0 || jam > 12) {

                    System.out.println("Jam tidak valid, ulangi!");

                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jam = sc.nextInt();
                }

                jamKerja[i][j] = jam;

                // Menghitung total jam kerja setiap hari
                totalPerHari[j] += jam;
            }
        }

        // Menampilkan rekap setiap pegawai
        System.out.println("\n===== REKAP JAM KERJA PEGAWAI =====");

        for (int i = 0; i < jumlahPegawai; i++) {

            int totalJam = 0;

            // Menghitung total jam kerja satu pegawai
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            // Membuat array 1 dimensi dari data satu pegawai
            int[] jamPegawai = jamKerja[i];

            // Memanggil function cariJamTerbanyak
            int jamTerbanyak = cariJamTerbanyak(jamPegawai);

            // Memanggil function tentukanStatusLembur
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama pegawai : " + nama[i]);
            System.out.println("Total jam kerja : " + totalJam);
            System.out.println("Jam kerja terbanyak : " + jamTerbanyak);
            System.out.println("Status : " + status);
        }

        // Menampilkan total jam kerja seluruh pegawai per hari
        System.out.println("\n===== TOTAL JAM KERJA PER HARI =====");

        for (int i = 0; i < 5; i++) {

            System.out.println("Hari ke-" + (i + 1) + " : "
                    + totalPerHari[i] + " jam");
        }

        // Mencari hari dengan total jam kerja tertinggi
        int jamTertinggi = totalPerHari[0];
        int hariTertinggi = 0;

        for (int i = 1; i < 5; i++) {

            if (totalPerHari[i] > jamTertinggi) {
                jamTertinggi = totalPerHari[i];
                hariTertinggi = i;
            }
        }

        System.out.println("\nHari dengan total jam kerja tertinggi: Hari ke-"
                + (hariTertinggi + 1));

        System.out.println("Total jam kerja: " + jamTertinggi + " jam");

    }
}

