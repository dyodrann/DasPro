// 2.1 PERCOBAAN 1 : Membuat Fungsi Tanpa Parameter

// public class Kafe_22 {
//     public static void Menu() {
        
//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }
//     public static void main(String[] args) {
//     Menu();

//     }
// }


//MODIFIKASI SOAL NO. 1 PERCOBAAN 1

// public class Kafe_22 {
//     public static void Menu() {
        
//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }

// // PERTANYAAN 1 :
// // fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe 

//     public static int jumlahMenu() {
//     return 6;
// }

//     public static void main(String[] args) {
//     Menu();

//     int jumlah = jumlahMenu();
//     System.out.println("Jumlah menu: " + jumlah);
//     }
// }


//MODIFIKASI SOAL NO. 2 PERCOBAAN 1

// public class Kafe_22 {
//     public static void Menu() {
        
//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }

//     // PERTANYAAN 2 : 
//     // Panggil fungsi Menu() sebanyak tiga kali di dalam fungsi main
//     public static void main(String[] args) {
//     Menu();
//     Menu();
//     Menu();
//     }
// }


//2.2 PERCOBAAN 2 : Membuat fungsi dengan parameter

// public static void Menu(String namaPelanggan, boolean isMember) {
//     System.out.println("Selamat datang, " + namaPelanggan + "!");

//     if (isMember) {
//         System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
//     }

//     System.out.println("===== MENU RESTO KAFE =====");
//     System.out.println("1. Kopi Hitam - Rp 15,000");
//     System.out.println("2. Cappuccino - Rp 20,000");
//     System.out.println("3. Latte - Rp 22,000");
//     System.out.println("4. Teh Tarik - Rp 12,000");
//     System.out.println("5. Roti Bakar - Rp 10,000");
//     System.out.println("6. Mie Goreng - Rp 18,000");
//     System.out.println("===========================");
//     System.out.println("Silakan pilih menu yang Anda inginkan.");
// }

// public static void main(String[] args) {
//     Menu("Budi", false);
// }


//MODIFIKASI SOAL NO. 3 PERCOBAAN 2

// public static void Menu(String namaPelanggan, boolean isMember) {
//     System.out.println("Selamat datang, " + namaPelanggan + "!");

//     if (isMember) {
//         System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
//     }

//     System.out.println("===== MENU RESTO KAFE =====");
//     System.out.println("1. Kopi Hitam - Rp 15,000");
//     System.out.println("2. Cappuccino - Rp 20,000");
//     System.out.println("3. Latte - Rp 22,000");
//     System.out.println("4. Teh Tarik - Rp 12,000");
//     System.out.println("5. Roti Bakar - Rp 10,000");
//     System.out.println("6. Mie Goreng - Rp 18,000");
//     System.out.println("===========================");
//     System.out.println("Silakan pilih menu yang Anda inginkan.");
// }

// // PERTANYAAN 3 :
// // a.) Menu ()
//     Modifikasi Menu();
//     public static void main(String[] args) {
//         Menu();
//     }

// // b.) Menu (true, “Andi”);
//     Modifikasi (true,"Andi");
//     public static void main(String[] args) {
//         Menu(true, "Andi");
// }


//MODIFIKASI SOAL NO. 4 PERCOBAAN 2

// import java.util.Scanner;

// public class Kafe_22 {

//     // PERTANYAAN 1 : 
//     // a) Tambahkan parameter jamKunjung (int) pada fungsi Menu
//     public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {

//         System.out.println("Selamat datang, " + namaPelanggan + "!");

//         if (isMember) {
//             System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
//         }

//         // Mengecek jam kunjung untuk Happy Hour
//         if (jamKunjung >= 14 && jamKunjung <= 16) {
//             System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
//         }

//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }

//     public static void main(String[] args) {
        
//     // PERTANYAAN 2 :
//     // b.)	Ubah fungsi main, status membet (y/n) dan Scanner
//         Scanner input = new Scanner(System.in);

//         // Meminta input nama pelanggan
//         System.out.print("Masukkan nama pelanggan: ");
//         String nama = input.nextLine();

//         // Meminta input status member
//         System.out.print("Apakah Anda member? (y/n): ");
//         String statusMember = input.nextLine();

//         // Mengubah jawaban y/n menjadi boolean
//         boolean isMember = statusMember.equalsIgnoreCase("y");

//         System.out.print("Masukkan jam kunjung (0-23): ");
//         int jam = input.nextInt();

//         Menu(nama, isMember, jam);

//     }
// }


// 2.3 PERCOBAAN 3 : Membuat Fungsi dengan Nilai Kembalian 

// import java.util.Scanner;

// public class Kafe_22 {

//     public static void Menu(String namaPelanggan, boolean isMember) {
//         System.out.println("Selamat Datang, " + namaPelanggan + "!");

//         if (isMember) {
//             System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
//         }

//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }

//     // Fungsi untuk menghitung total harga
//     public static int hitungTotalHarga02(int pilihanMenu, int banyakItem) {

//         int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

//         int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

//         return hargaTotal;
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         Menu("Andi", true);

//         System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
//         int pilihanMenu = sc.nextInt();

//         System.out.print("Masukkan jumlah item yang ingin dipesan: ");
//         int banyakItem = sc.nextInt();

//         int totalBayar = hitungTotalHarga02(pilihanMenu, banyakItem);

//         System.out.println("Total harga untuk pesanan Anda: Rp " + totalBayar);

//     }
// }


// MODIFIKASI SOAL NO. 2 PERCOBAAN 3

// import java.util.Scanner;

// public class Kafe_22 {

//     public static void Menu(String namaPelanggan, boolean isMember) {
//         System.out.println("Selamat Datang, " + namaPelanggan + "!");

//         if (isMember) {
//             System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
//         }

//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }

//     // PERTANYAAN 2 : 
//     // a) Panggil hitungTotalHargaNoAbsen 
//     public static int hitungTotalHarga22(int pilihanMenu, int banyakItem) {

//         int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

//         int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        
//     // b.) Hapus baris return hargaTotal; lalu kompilasi
//         return hargaTotal;
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         Menu("Andi", true);

//         System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
//         int pilihanMenu = sc.nextInt();

//         System.out.print("Masukkan jumlah item yang ingin dipesan: ");
//         int banyakItem = sc.nextInt();

//         int totalBayar = hitungTotalHarga22(pilihanMenu, banyakItem);

//         System.out.println("Total harga untuk pesanan Anda: Rp " + totalBayar);

//     }
// }


// MODIFIKASI SOAL NO. 3 PERCOBAAN 3

// import java.util.Scanner;

// public class Kafe_22 {

//     public static void Menu(String namaPelanggan, boolean isMember) {
//         System.out.println("Selamat Datang, " + namaPelanggan + "!");

//         if (isMember) {
//             System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
//         }

//         System.out.println("===== MENU RESTO KAFE =====");
//         System.out.println("1. Kopi Hitam - Rp 15,000");
//         System.out.println("2. Cappuccino - Rp 20,000");
//         System.out.println("3. Latte - Rp 22,000");
//         System.out.println("4. Teh Tarik - Rp 12,000");
//         System.out.println("5. Roti Bakar - Rp 10,000");
//         System.out.println("6. Mie Goreng - Rp 18,000");
//         System.out.println("===========================");
//         System.out.println("Silakan pilih menu yang Anda inginkan.");
//     }

//     public static int hitungTotalHarga22(int pilihanMenu, int banyakItem) {

//         int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

//         int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        
//         return hargaTotal;
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         Menu("Andi", true);


//     // PERTANYAAN 3 :
//     // a.) Pengguna dapat memesan lebih dari satu jenis menu
//         int totalBayar = 0;
//         String lanjut;

//         do {
//             System.out.print("Masukkan nomor menu (1-6): ");
//             int pilihanMenu = sc.nextInt();

//             System.out.print("Masukkan jumlah item: ");
//             int banyakItem = sc.nextInt();
        
//     // b.) Nomor menu di luar 1 sampai 6 ditolak
//             if (pilihanMenu < 1 || pilihanMenu > 6) {
//                 System.out.println("Menu tidak tersedia");
//             } else if (banyakItem <= 0) {
//                 System.out.println("Jumlah item harus lebih dari 0");
//             } else {
//                 int harga = hitungTotalHarga22(
//                     pilihanMenu, banyakItem
//                 );

//                 totalBayar += harga;
//                 System.out.println("Harga pesanan: Rp" + harga);
//             }

//             System.out.print("Tambah pesanan? (y/n): ");
//             lanjut = sc.next();

//         } while (lanjut.equalsIgnoreCase("y"));

//         System.out.println("Total seluruh pesanan: Rp" + totalBayar);
        
//     }
// }


// MODIFIKASI SOAL NO. 4 PERCOBAAN 3

import java.util.Scanner;

public class Kafe_22 {

    public static void Menu(String namaPelanggan, boolean isMember) {

        System.out.println("Selamat Datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }

    public static int hitungTotalHarga22(int pilihanMenu, int banyakItem) {

        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }

 // PERTANYAAN 4 :
 // a.) Jika kodePromo adalah "DISKON50", diskonnya 50%. Jika "DISKON30", diskonnya 30%. 
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {

        double persentaseDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persentaseDiskon += 0.50;

        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persentaseDiskon += 0.30;

        } else {
            System.out.println("Kode promo invalid");
        }

    // b) Pelanggan member mendapat tambahan diskon 10%. 
        if (isMember) {
            persentaseDiskon += 0.10;
        }

        int diskon = (int) (total * persentaseDiskon);

        return diskon;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = sc.nextLine();

        System.out.print("Apakah member? (y/n): ");
        boolean member = sc.next().equalsIgnoreCase("y");

        Menu(namaPelanggan, member);

        int totalBayar = 0;
        int pilihanMenu;
        int banyakItem;

        do {
            System.out.print("\nMasukkan nomor menu (0 untuk selesai): ");
            pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia!");

            } else {

                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                banyakItem = sc.nextInt();

                int harga = hitungTotalHarga22(pilihanMenu, banyakItem);

                totalBayar += harga;

                System.out.println("Harga pesanan: Rp " + harga);
            }

        } while (pilihanMenu != 0);

        System.out.print("\nKode promo: ");
        String kode = sc.next();

        int diskon = hitungDiskon(totalBayar, kode, member);


        // c)Fungsi main menampilkan total harga, besar diskon, dan total yang harus dibayar.
        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga: Rp " + totalBayar);
        System.out.println("Besar diskon: Rp " + diskon);
        System.out.println("Total bayar: Rp " + (totalBayar - diskon));

    }
}
