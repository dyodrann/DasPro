import java.util.Scanner;

public class NilaiMhs_22 {

// Menghitung nilai akhir
    public static double hitungNilaiAkhir(
            double kuis, double uts, double uas, double rataTugas) {

        double nilaiAkhir = (0.35 * kuis)
                + (0.15 * uts)
                + (0.30 * uas)
                + (0.20 * rataTugas);

        return nilaiAkhir;
    }

// Tentukan status kelulusan
    public static String tentukanStatus(double nilaiAkhir) {

        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String tambah;

// Input data Mhs
        do {

            System.out.println("\n===== INPUT DATA MAHASISWA =====");

            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            System.out.print("Nilai Kuis: ");
            double kuis = sc.nextDouble();

            while (kuis < 0 || kuis > 100) {

                System.out.println("Nilai tidak valid, ulangi!");

                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();
            }

            System.out.print("Nilai UTS: ");
            double uts = sc.nextDouble();

            while (uts < 0 || uts > 100) {

                System.out.println("Nilai tidak valid, ulangi!");

                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();
            }

            System.out.print("Nilai UAS: ");
            double uas = sc.nextDouble();

            while (uas < 0 || uas > 100) {

                System.out.println("Nilai tidak valid, ulangi!");

                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();
            }

// Array untuk menyimpan 5 nilai tugas
            double[] tugas = new double[5];

            double totalTugas = 0;

// Input 5 nilai tugas
            for (int i = 0; i < tugas.length; i++) {

                System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                tugas[i] = sc.nextDouble();

                // Validasi nilai tugas
                while (tugas[i] < 0 || tugas[i] > 100) {

                    System.out.println("Nilai tidak valid, ulangi!");

                    System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                    tugas[i] = sc.nextDouble();
                }

                totalTugas += tugas[i];
            }

            double rataTugas = totalTugas / tugas.length;

// Function hitungNilaiAkhir
            double nilaiAkhir = hitungNilaiAkhir(
                    kuis, uts, uas, rataTugas);

// Function tentukanStatus
            String status = tentukanStatus(nilaiAkhir);

            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

// Menampilkan hasil nilai mahasiswa
            System.out.println("\n===== HASIL NILAI MAHASISWA =====");

            System.out.println("Nama mahasiswa : " + nama);
            System.out.println("Rata-rata tugas : " + rataTugas);
            System.out.println("Nilai akhir : " + nilaiAkhir);
            System.out.println("Status : " + status);

            sc.nextLine();

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

// Tampilkan jumlah mahasiswa, jumlah lulus, dan jumlah tidak lulus.
        System.out.println("\n===== REKAP SELURUH MAHASISWA =====");

        System.out.println("Jumlah mahasiswa : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

    }
}
