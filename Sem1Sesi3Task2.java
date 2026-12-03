import java.util.Scanner;

public class Sem1Sesi3Task2 {
    public static void main(String[] args) {
        /*
         * SESI 3 - TUGAS KONDISI PERCABANGAN
         * Roby Ihtishama Koernia - TI26G
         */

        // 2. Soal Sistem Penerimaan Calon Programmer
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input nilai coding dan nilai interview
        System.out.print("Masukkan Nilai Coding (0-100): ");
        int nilai_coding = input.nextInt();
        System.out.print("Masukkan Nilai Interview (A/B/C/D/E): ");
        String nilai_interview = input.next();

        // tentukan hasil test coding
        String hasil_coding;
        if (nilai_coding > 80) {
            hasil_coding = "LOLOS";
        } else if (nilai_coding >= 60) {
            hasil_coding = "DIPERTIMBANGKAN";
        } else {
            hasil_coding = "GAGAL";
        }

        // tentukan hasil test interview
        boolean lolos_interview = nilai_interview.equalsIgnoreCase("A") || nilai_interview.equalsIgnoreCase("B");

        // Output hasil
        System.out.println("\nHasil Test Coding    : " + hasil_coding);
        if (lolos_interview) {
            System.out.println("Hasil Test Interview : LOLOS");
        } else {
            System.out.println("Hasil Test Interview : GAGAL");
        }

        if ((hasil_coding.equals("LOLOS") || hasil_coding.equals("DIPERTIMBANGKAN")) && lolos_interview) {
            System.out.println("Selamat Kamu Berhasil Menjadi Calon Programmer");
        } else {
            System.out.println("Maaf Kamu Belum Berhasil Menjadi Calon Programmer");
        }

        // tutup scanner
        input.close();
    }
}