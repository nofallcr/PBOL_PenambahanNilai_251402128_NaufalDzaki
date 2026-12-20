package PenambahanNilai;

import java.util.Scanner;

public class Soal3 {


        public static final int HARGA_KOPI = 5000;
        public static final int HARGA_TEH = 3000;
        public static final int MIN_DISC = 50000;


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Jumlah Kopi: ");
            int jumlahkopi = input.nextInt();
            System.out.print("Jumlah teh: ");
            int jumlahteh = input.nextInt();

            int totalKopi = HARGA_KOPI * jumlahkopi;
            int totalteh = HARGA_TEH * jumlahteh;
            int totalharga = (HARGA_KOPI * jumlahkopi + HARGA_TEH * jumlahteh);

           double diskon = 0;
           if (totalharga >= MIN_DISC) {
               diskon = totalharga * 0.1;
           } else {
               diskon = 0;
           }
           double totalbayar =  totalharga - diskon ;


            tampilkanstruk(jumlahkopi, jumlahteh, totalharga, diskon, totalbayar);
            input.close();
        }

        static void tampilkanstruk(int jumlahkopi, int jumlahteh, int totalharga, double diskon, double totalbayar) {
            System.out.println("\n=== STRUK PESANAN ===");
            System.out.println(" jumlah Kopi : " + jumlahkopi) ;
            System.out.println(" jumlah Teh  : " + jumlahteh) ;
            System.out.println(" Total harga : " + totalharga) ;
            System.out.println(" Diskon      : " + diskon) ;
            System.out.println(" Total Bayar : " + totalbayar) ;
        }

    }

