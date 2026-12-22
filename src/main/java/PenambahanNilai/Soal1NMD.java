// Mengelompokkan file ini ke dalam folder/package PenambahanNilai agar struktur proyek tetap rapi dan tidak bentrok dengan class di package lain
package PenambahanNilai;

// Mengimpor pustaka Scanner agar program dapat membaca input yang diketik oleh pengguna melalui keyboard
import java.util.Scanner;

// Mendefinisikan class utama dengan nama Soal1 sesuai nama file agar dapat dijalankan oleh Java
public class Soal1NMD {

    // Menyimpan harga kopi sebagai konstanta agar nilainya tetap, konsisten, dan tidak berubah saat program berjalan
    public static final int HARGA_KOPI = 5000;
    // Menyimpan harga teh sebagai konstanta agar nilainya terkunci dan mudah diubah di satu tempat jika suatu saat tarif berubah
    public static final int HARGA_TEH = 3000;
    // Menyimpan batas minimal belanja untuk diskon sebagai konstanta agar aturan promo jelas
    public static final int MIN_DISC = 50000;

    // Titik awal eksekusi program yang pertama kali dipanggil Java saat file dijalankan
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menghubungkan program dengan input standar dari keyboard
        Scanner input = new Scanner(System.in);
        // Memberi tahu pengguna data apa yang harus dimasukkan agar pengguna tidak bingung saat program menunggu input
        System.out.print("Jumlah Kopi: ");
        // Mengambil angka bulat dari ketikan pengguna untuk menentukan banyaknya gelas kopi yang dipesan
        int jumlahkopi = input.nextInt();
        // Menampilkan panduan input berikutnya agar pengguna tahu giliran memasukkan jumlah teh
        System.out.print("Jumlah teh: ");
        // Menyimpan jumlah gelas teh sebagai angka bulat agar nantinya bisa langsung dipakai dalam operasi perkalian
        int jumlahteh = input.nextInt();

        // Menghitung subtotal harga kopi dari harga satuan dikali jumlah gelas kopi yang dipesan
        int totalKopi = HARGA_KOPI * jumlahkopi;
        // Menghitung subtotal harga teh dari harga satuan dikali jumlah gelas teh yang dipesan
        int totalteh = HARGA_TEH * jumlahteh;
        // Menjumlahkan seluruh biaya kopi dan teh untuk mendapatkan total belanja sebelum potongan diskon
        int totalharga = (HARGA_KOPI * jumlahkopi + HARGA_TEH * jumlahteh);

        // Menginisialisasi diskon dengan nilai 0 sebagai nilai awal agar aman jika total belanja tidak memenuhi syarat promo
        double diskon = 0;
        // Memeriksa apakah total belanja mencapai atau melampaui batas minimum untuk berhak mendapatkan potongan harga
        if (totalharga >= MIN_DISC) {
            // Menghitung besarnya potongan sebesar 10% dari total harga karena pelanggan memenuhi syarat minimum belanja
            diskon = totalharga * 0.1;
            // Menangani kondisi ketika total belanja belum mencapai batas minimum diskon
        } else {
            // Memastikan nilai diskon tetap 0 karena pelanggan belum memenuhi syarat promo
            diskon = 0;
        }
        // Mengurangi total harga dengan diskon untuk memperoleh nominal akhir yang wajib dibayar pelanggan
        double totalbayar = totalharga - diskon;

        // Memanggil method terpisah untuk mencetak struk agar kode di dalam main tetap bersih, ringkas, dan mudah dibaca
        tampilkanstruk(jumlahkopi, jumlahteh, totalharga, diskon, totalbayar);
        // Menutup objek Scanner setelah seluruh input selesai digunakan untuk mencegah kebocoran sumber daya memori
        input.close();
    }

    // Membuat method khusus untuk pencetakan struk agar tugas menampilkan output terpisah rapi dari logika perhitungan
    static void tampilkanstruk(int jumlahkopi, int jumlahteh, int totalharga, double diskon, double totalbayar) {
        // Mencetak baris baru dan judul struk agar hasil output terpisah jelas dari bagian input sebelumnya
        System.out.println("\n=== STRUK PESANAN ===");
        // Menampilkan kembali jumlah kopi yang dipesan sebagai bukti rincian pesanan pelanggan
        System.out.println(" jumlah Kopi : " + jumlahkopi);
        // Menampilkan kembali jumlah teh yang dipesan agar pelanggan bisa memverifikasi pesanannya
        System.out.println(" jumlah Teh  : " + jumlahteh);
        // Menampilkan total harga awal sebelum dipotong diskon agar rincian perhitungan transparan
        System.out.println(" Total harga : " + totalharga);
        // Menampilkan nominal potongan harga yang didapat agar pelanggan tahu besar penghematannya
        System.out.println(" Diskon      : " + diskon);
        // Menampilkan total akhir setelah diskon sebagai jumlah pasti yang harus dibayar pelanggan
        System.out.println(" Total Bayar : " + totalbayar);
    }

}