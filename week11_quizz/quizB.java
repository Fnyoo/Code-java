package week11_quizz;

import java.util.Scanner;

public class quizB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = "Andi Pratama";
        int noAbsen = 7;
        int k = noAbsen % 5;

        System.out.println("Nama : " + nama);
        System.out.println("Kode personal K = " + k);

        System.out.print("Jumlah rak : ");
        int jumlahRak = sc.nextInt();

        int rakTerpanas = 0;
        double rataTertinggi = -1;
        int jumlahKritis = 0;

        int i = 1;

        // Berapa kali badan inner loop dijalankan untuk ilustrasi pada soal ini?
        while (i <= jumlahRak) {

            double total = 0;
            int pembacaan = 0;

            System.out.println("Rak " + i + " (ketik -1 untuk selesai)");

            while (true) {
                System.out.print("Suhu: ");
                double suhu = sc.nextDouble();

                if (suhu == -1) {
                    break;
                }

                total += suhu;
                pembacaan++;
            }

            double rata = 0;

            if (pembacaan > 0) {
                rata = total / pembacaan;
            }

            String status;

            if (pembacaan == 0) {
                status = "Tidak Ada Data";
            } else if (rata >= 30 + k) {
                status = "Kritis";
                jumlahKritis++;
            } else {
                status = "Normal";
            }

            System.out.printf(
                "Pembacaan: %d | Rata: %.2f | %s%n",
                pembacaan, rata, status
            );

            if (pembacaan > 0 && rata > rataTertinggi) {
                rataTertinggi = rata;
                rakTerpanas = i;
            }

            i++;
        }

        System.out.println("==============================");

        if (rakTerpanas == 0) {
            System.out.println("Rak terpanas : 0");
            System.out.printf("Rata-rata tertinggi : %.2f%n", 0.0);
        } else {
            System.out.println("Rak terpanas : " + rakTerpanas);
            System.out.printf("Rata-rata tertinggi : %.2f%n",
                              rataTertinggi);
        }

        System.out.println("Jumlah rak Kritis : " + jumlahKritis);

        sc.close();
    }
}

