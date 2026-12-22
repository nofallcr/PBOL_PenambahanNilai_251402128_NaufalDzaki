// Mengelompokkan file ini ke dalam package PenambahanNilai agar struktur folder proyek rapi dan tidak bentrok dengan class lain
package PenambahanNilai;

// Mengimpor pustaka Scanner untuk membaca input (saat ini belum terpakai karena durasi jam parkir sudah ditentukan langsung)
import java.util.Scanner;

// Mendefinisikan class utama bernama Soal3 agar sesuai dengan nama file Java
public class Soal3 {

    // Membungkus logika perhitungan dan eksekusi parkir kampus ke dalam class ParkirKampus
    public class ParkirKampus {

        // Membuat method terpisah dengan parameter jam dan nilai balik int agar aturan tarif cukup ditulis satu kali lalu bisa dipanggil berulang
        public static int hitungBiaya(int jam) {
            // Menyiapkan variabel untuk menampung hasil perhitungan biaya parkir sebelum dikembalikan ke pemanggil
            int biaya;

            // Memeriksa durasi tidak valid (0 jam atau negatif) agar program tidak mengenakan tarif pada motor yang tidak parkir
            if (jam <= 0) {
                // Langsung mengembalikan biaya 0 agar perhitungan tarif tidak dilanjutkan untuk durasi tidak valid
                return 0;
                // Memeriksa apakah motor hanya parkir selama 1 jam untuk menerapkan tarif dasar
            } else if (jam == 1) {
                // Menetapkan biaya tetap sebesar 3000 karena tarif jam pertama adalah Rp3.000
                biaya = 3000;
                // Menangani kondisi ketika motor parkir lebih dari 1 jam
            } else {
                // Menjumlahkan tarif jam pertama dengan biaya jam tambahan (dikurangi 1 agar jam pertama tidak dihitung dua kali)
                biaya = 3000 + (jam - 1) * 2000;
            }

            // Memeriksa apakah hasil perhitungan melebihi batas maksimal tarif harian sebesar Rp15.000
            if (biaya > 15000) {
                // Memangkas biaya menjadi 15000 agar tetap mematuhi aturan batas tarif maksimal per hari
                biaya = 15000;
            }

            // Mengembalikan nilai biaya akhir ke tempat method ini dipanggil agar bisa ditampilkan atau dijumlahkan
            return biaya;
        }

        // Titik awal eksekusi program yang dijalankan pertama kali oleh Java
        public static void main(String[] args) {
            // Memanggil method hitungBiaya untuk motor pertama yang parkir 1 jam dan menyimpan hasilnya
            int motor1 = hitungBiaya(1);
            // Memanggil kembali method yang sama untuk motor kedua yang parkir 4 jam agar tidak perlu menyalin ulang logika tarif
            int motor2 = hitungBiaya(4);
            // Memanggil kembali method yang sama untuk motor ketiga yang parkir 10 jam untuk menguji aturan batas maksimal harian
            int motor3 = hitungBiaya(10);

            // Menjumlahkan biaya dari ketiga motor untuk mengetahui total pendapatan parkir keseluruhan
            int totalPendapatan = motor1 + motor2 + motor3;

            // Menampilkan biaya parkir motor pertama agar rincian tarif 1 jam terlihat jelas di layar
            System.out.println("Motor 1 (1 jam)  : Rp" + motor1);
            // Menampilkan biaya parkir motor kedua agar rincian tarif 4 jam terlihat jelas di layar
            System.out.println("Motor 2 (4 jam)  : Rp" + motor2);
            // Menampilkan biaya parkir motor ketiga agar pengguna bisa memastikan tarif maksimal Rp15.000 berlaku
            System.out.println("Motor 3 (10 jam) : Rp" + motor3);
            // Menampilkan total pendapatan dari ketiga motor sebagai ringkasan akhir bagi petugas parkir
            System.out.println("Total pendapatan : Rp" + totalPendapatan);
        }
    }
}