import java.util.Scanner;

public class Sem1Sesi3Task5 {
    public static void main(String[] args) {
        /*
         * SESI 3 - TUGAS KONDISI PERCABANGAN
         * Roby Ihtishama Koernia - TI26G
         */

        // 5. Soal Tarif Wahana Bermain Disney Island
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input umur dan tinggi anak
        System.out.print("Masukkan Umur Anak (tahun): ");
        int umur = input.nextInt();
        System.out.print("Masukkan Tinggi Anak (cm): ");
        int tinggi = input.nextInt();

        // Deklarasi tarif
        int tarif = 0;

        // hitung tarif sesuai umur dan tinggi
        if (umur < 1) {
            System.out.println("\nDilarang masuk");
        } else {
            if (umur < 3) {
                tarif = 30000;
                if (umur >= 2 && tinggi > 70) {
                    tarif += 10000;
                }
            } else if (umur < 7) {
                tarif = 40000;
                if (umur >= 4 && tinggi > 120) {
                    tarif += 15000;
                }
            } else if (umur < 10) {
                tarif = 50000;
                if (umur >= 8 && tinggi > 150) {
                    tarif += 20000;
                }
            } else {
                tarif = 80000;
            }

            // Output tarif
            System.out.println("\n===== TARIF DISNEY ISLAND =====");
            System.out.println("Umur   : " + umur + " tahun");
            System.out.println("Tinggi : " + tinggi + " cm");
            System.out.println("Tarif  : Rp " + tarif);
        }

        // tutup scanner
        input.close();
    }
}