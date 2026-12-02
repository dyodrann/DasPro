import java.util.Scanner;

public class Internet_22 {

//  Hitung rata-rata kecepatan dari uji yang berhasil saja (jika semua uji gagal, rata-rata dianggap 0)
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {

        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (int i = 0; i < hasilUji.length; i++) {
            if (hasilUji[i] != 0) {
                total += hasilUji[i];
            }
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }

        return total / jumlahBerhasil;
    }
//Status
    public static String tentukanStatus(double rataRata) {

        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];

        int jumlahGagal = 0;

        System.out.println("=== EVALUASI KECEPATAN INTERNET ===");

// Input kelima hasil uji satu per satu, simpan ke dalam array berukuran 5 dan Hitung jumlah uji yang gagal (bernilai 0).
        for (int i = 0; i < hasilUji.length; i++) {

            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();

            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);

        String status = tentukanStatus(rataRata);

        System.out.println("\n=== HASIL EVALUASI ===");
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata kecepatan : " + rataRata + " Mbps");
        System.out.println("Status internet : " + status);

    }
}
