import java.util.Scanner;

public class Tugas01_22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int JUMLAH_RESPONDEN = 10;
        int JUMLAH_PERTANYAAN = 6;
        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        System.out.println("=== INPUT HASIL SURVEI (nilai 1-5) ===");
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("Responden " + (i + 1) + ":");
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan " + (j + 1) + ": ");
                    nilai = input.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Nilai harus 1-5, silakan ulangi.");
                    }
                } while (nilai < 1 || nilai > 5);
                survei[i][j] = nilai;
            }
        }

        System.out.println("\n=== DATA HASIL SURVEI ===");
        System.out.print("Responden\t");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            System.out.print("P" + (j + 1) + "\t");
        }
        System.out.println();
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.print("R" + (i + 1) + "\t\t");
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                System.out.print(survei[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\n=== RATA-RATA PER RESPONDEN ===");
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            int total = 0;
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                total += survei[i][j];
            }
            double rata = (double) total / JUMLAH_PERTANYAAN;
            System.out.printf("Responden %d : %.2f%n", (i + 1), rata);
        }

        System.out.println("\n=== RATA-RATA PER PERTANYAAN ===");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            int total = 0;
            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                total += survei[i][j];
            }
            double rata = (double) total / JUMLAH_RESPONDEN;
            System.out.printf("Pertanyaan %d : %.2f%n", (j + 1), rata);
        }

        int totalSemua = 0;
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalSemua += survei[i][j];
            }
        }
        double rataKeseluruhan = (double) totalSemua / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);
        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.printf("Rata-rata kepuasan pelanggan : %.2f%n", rataKeseluruhan);

        input.close();
    }
}