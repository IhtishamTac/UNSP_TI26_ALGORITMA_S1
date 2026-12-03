import java.util.Scanner;

public class Sem1Sesi3Task3 {
    public static void main(String[] args) {
        /*
         * SESI 3 - TUGAS KONDISI PERCABANGAN
         * Roby Ihtishama Koernia - TI26G
         */

        // 3. Soal Nomor Punggung Klub Sepak Bola PERSEGI FC
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input nomor punggung
        System.out.print("Masukkan Nomor Punggung: ");
        int nomor = input.nextInt();

        System.out.println("\nNomor punggung " + nomor + " dapat berfungsi sebagai:");

        // pemain boleh memiliki lebih dari 1 posisi, jadi pakai if terpisah
        if (nomor % 2 == 0) {
            System.out.println("- Target Attacker");
            // genap antara 50 - 100
            if (nomor >= 50 && nomor <= 100) {
                System.out.println("- Berhak dipilih menjadi Kapten Team");
            }
        } else {
            System.out.println("- Defender");
            // ganjil lebih dari 90
            if (nomor > 90) {
                System.out.println("- Playmaker");
            }
            // ganjil kelipatan 3 dan 5
            if (nomor % 3 == 0 && nomor % 5 == 0) {
                System.out.println("- Keeper");
            }
        }

        // tutup scanner
        input.close();
    }
}