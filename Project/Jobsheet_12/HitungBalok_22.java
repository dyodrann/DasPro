// 2.5 PERCOBAAN 5 :Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

// import java.util.Scanner;

//     public class HitungBalok_22 {
    
//             public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);
//                 int p, l, t, L, vol;

//                 System.out.print("Masukkan panjang : ");
//                 p = input.nextInt();

//                 System.out.print("Masukkan Lebar : ");
//                 l = input.nextInt();

//                 System.out.print("Masukkan Tinggi : ");
//                 t = input.nextInt();

//                 L = p*l;
//                 System.out.println("Luas persegi panjang adalah " + L);
//                 vol = p*l*t;
//                 System.out.println("Volume balok adalah " + vol);

//             }
// }


// MODIFIKASI SOAL NO. 1 PERCOBAAN 5
// Tanpa fungsi
// import java.util.Scanner;

//     public class HitungBalok_22 {
    
//             public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);
//                 int p, l, t, L, vol;

//                 System.out.print("Masukkan panjang : ");
//                 p = input.nextInt();

//                 System.out.print("Masukkan Lebar : ");
//                 l = input.nextInt();

//                 System.out.print("Masukkan Tinggi : ");
//                 t = input.nextInt();

//                 L = p*l;
//                 System.out.println("Luas persegi panjang adalah " + L);
//                 vol = p*l*t;
//                 System.out.println("Volume balok adalah " + vol);

//             }
// }

// Menggunakan fungsi
// import java.util.Scanner;

//     public class HitungBalok_22 {

//         static int hitungLuas(int pjg, int lb){
//             int Luas = pjg * lb;
            
//             return Luas;
//         }

//         static int HitungVolume (int tinggi, int a, int b) {
//             int volume = hitungLuas (a,b) * tinggi;

//             return volume;
//         }
    
//             public static void main(String[] args) {
//                 Scanner input = new Scanner(System.in);
//                 int p, l, t, L, vol;

//                 System.out.print("Masukkan panjang : ");
//                 p = input.nextInt();

//                 System.out.print("Masukkan Lebar : ");
//                 l = input.nextInt();

//                 System.out.print("Masukkan Tinggi : ");
//                 t = input.nextInt();

//                 L = p*l;
//                 System.out.println("Luas persegi panjang adalah " + L);
//                 vol = p*l*t;
//                 System.out.println("Volume balok adalah " + vol);

//             }
// }


// MODIFIKASI SOAL NO. 4 PERCOBAAN 5
import java.util.Scanner;

    public class HitungBalok_22 {

        static int hitungLuas(int pjg, int lb){
            int Luas = pjg * lb;
            
            return Luas;
        }

        static int hitungVolume (int tinggi, int a, int b) {
            int volume = hitungLuas (a,b) * tinggi;

            return volume;
        }
        // fungsi hitungLuasPermukaanBalok
        static int hitungLuasPermukaanBalok (int p, int l, int t){
            return 2 * (hitungLuas(p,l) + hitungLuas (p,t) + hitungLuas (l,t));
        }
            public static void main(String[] args) {
                Scanner input = new Scanner(System.in);
                for (int i = 1; i <=3; i++){
                    System.out.println("=== Balok ke - " + i + "====");
                
                    int p, l, t, L, vol;

                System.out.print("Masukkan panjang : ");
                p = input.nextInt();

                System.out.print("Masukkan Lebar : ");
                l = input.nextInt();

                System.out.print("Masukkan Tinggi : ");
                t = input.nextInt();

                L = hitungLuas(p, l);
                System.out.println("Luas persegi panjang adalah " + L);
                vol = hitungVolume(t,p,l);
                System.out.println("Volume balok adalah " + vol);
                System.out.println("Luas Permukaan Balok adalah " + hitungLuasPermukaanBalok(p,l,t));
                }

            }
}


