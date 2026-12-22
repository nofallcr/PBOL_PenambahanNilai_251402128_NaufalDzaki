// Mengelompokkan file ini ke dalam package PenambahanNilai agar struktur folder proyek tetap terorganisasi dan terhindar dari konflik nama class
package PenambahanNilai;

// Mengimpor class Scanner untuk kebutuhan pembacaan input pengguna (saat ini belum terpakai karena nilai sudah ditentukan langsung di dalam array)
import java.util.Scanner;

// Mendefinisikan class utama bernama Soal2 sesuai nama file agar dapat dikenali dan dijalankan oleh Java
public class Soal2 {
    // Titik awal eksekusi program yang pertama kali dipanggil Java saat file dijalankan
    public static void main(String[] args) {

        // Menyimpan kelima nilai kuis ke dalam satu array agar mudah diolah menggunakan perulangan tanpa membuat banyak variabel terpisah
        int[] nilai = {70, 85, 90, 60, 75};
        // Menginisialisasi penampung jumlah nilai dari 0 agar hasil penjumlahan di dalam perulangan dimulai dari nilai netral
        int total = 0;
        // Menjadikan elemen pertama sebagai patokan awal nilai tertinggi agar perbandingan tetap akurat untuk rentang nilai berapa pun
        int tertinggi = nilai[0];
        // Menjadikan elemen pertama sebagai patokan awal nilai terendah agar tidak salah membandingkan dengan angka 0 yang belum tentu ada di array
        int terendah = nilai[0];

        // Menelusuri setiap elemen array dari indeks 0 sampai terakhir agar seluruh nilai diproses satu per satu secara otomatis
        for (int i = 0; i < nilai.length; i++) {
            // Menambahkan nilai kuis saat ini ke dalam total agar jumlah keseluruhan nilai terkumpul di akhir perulangan
            total += nilai[i];

            // Memeriksa apakah nilai saat ini lebih besar dari rekor tertinggi sementara
            if (nilai[i] > tertinggi) {
                // Memperbarui nilai tertinggi jika ditemukan angka yang lebih besar
                tertinggi = nilai[i];
            }
            // Memeriksa apakah nilai saat ini lebih kecil dari rekor terendah sementara
            if (nilai[i] < terendah) {
                // Memperbarui nilai terendah jika ditemukan angka yang lebih kecil
                terendah = nilai[i];
            }
        }

        // Mengubah total menjadi double sebelum dibagi jumlah data agar angka desimal rata-rata tidak terpotong oleh pembagian integer
        double ratarata = (double) total / nilai.length;
        // Menyiapkan variabel teks untuk menampung keputusan kelulusan berdasarkan hasil rata-rata
        String status;

        // Mengecek apakah rata-rata memenuhi atau melampaui batas minimal kelulusan yaitu 70
        if (ratarata >= 70) {
            // Menetapkan status lulus karena rata-rata telah memenuhi standar minimum
            status = "lulus";
            // Menangani kondisi ketika rata-rata berada di bawah batas kelulusan 70
        } else {
            // Menetapkan status remedial agar mahasiswa tahu harus mengulang karena belum mencapai standar minimum
            status = "Remedial";
        }

        // Menampilkan hasil perhitungan rata-rata agar pengguna dapat melihat nilai akhirnya
        System.out.println("Rata-rata      : " + ratarata);
        // Menampilkan nilai kuis tertinggi sebagai informasi capaian terbaik dari array
        System.out.println("Nilai tertinggi: " + tertinggi);
        // Menampilkan nilai kuis terendah sebagai informasi capaian terendah dari array
        System.out.println("Nilai terendah : " + terendah);
        // Menampilkan keputusan akhir kelulusan berdasarkan hasil evaluasi rata-rata
        System.out.println("Status         : " + status);
    }
}