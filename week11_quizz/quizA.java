package week11_quizz;

import java.util.Scanner;

public class quizA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = "Andi Pratama";
        int noAbsen = 7;
        int k = noAbsen % 5;

        System.out.println("Nama : " + nama);
        System.out.println("Kode personal K = " + k);

        System.out.print("Jumlah tim : ");
        int jumlahTim = sc.nextInt();

        System.out.print("Jumlah ronde : ");
        int jumlahRonde = sc.nextInt();

        double rataTertinggi = -1;
        int timTerbaik = 0;
        int jumlahUnggulan = 0;

        // Berapa kali badan inner loop dijalankan untuk ilustrasi pada soal ini?
        for (int i = 1; i <= jumlahTim; i++) {

            int total = 0;
            int dimainkan = 0;

            System.out.println("Tim " + i);

            for (int j = 1; j <= jumlahRonde; j++) {
                System.out.print("Skor ronde " + j + ": ");
                int skor = sc.nextInt();

                if (skor != 0) {
                    total += skor;
                    dimainkan++;
                }
            }

            double rata = 0;

            if (dimainkan > 0) {
                rata = (double) total / dimainkan;
            }

            String status;

            if (dimainkan == 0) {
                status = "Gugur";
            } else if (rata >= 20 + k) {
                status = "Unggulan";
                jumlahUnggulan++;
            } else {
                status = "Reguler";
            }

            System.out.printf(
                "Main: %d | Rata: %.2f | %s%n",
                dimainkan, rata, status
            );

            if (rata > rataTertinggi) {
                rataTertinggi = rata;
                timTerbaik = i;
            }
        }

        System.out.println("==============================");
        System.out.println("Tim terbaik : " + timTerbaik);
        System.out.printf("Rata-rata tertinggi : %.2f%n",
                          rataTertinggi);
        System.out.println("Jumlah tim Unggulan : "
                           + jumlahUnggulan);

        sc.close();
    }
}

