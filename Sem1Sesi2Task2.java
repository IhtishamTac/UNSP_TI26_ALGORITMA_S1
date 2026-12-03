import java.util.Scanner;

public class Sem1Sesi2Task2 {
    public static void main(String[] args) {
        /*
         * SESI 2 - TUGAS VARIABEL DAN TIPE DATA
         * Roby Ihtishama Koernia - TI26G
         */

        // 2. Soal Sistem Penghitung Nilai Akhir Mata Kuliah
        Scanner input = new Scanner(System.in);

        // input data mahasiswa
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();
        String mataKuliah = "Algoritma dan Pemrograman";

        // input nilai
        System.out.print("Masukkan Nilai Tugas: ");
        int nilai_tugas = input.nextInt();
        System.out.print("Masukkan Nilai UTS: ");
        int nilai_uts = input.nextInt();
        System.out.print("Masukkan Nilai UAS: ");
        int nilai_uas = input.nextInt();

        // bobot nilai
        float bobot_tugas = (float) 0.30;
        float bobot_uts = (float) 0.30;
        float bobot_uas = (float) 0.40;

        // Hitung nilai akhir
        double nilai_akhir = (nilai_tugas * bobot_tugas) + (nilai_uts * bobot_uts) + (nilai_uas * bobot_uas);

        // Output hasil
        System.out.println("\n===== NILAI AKHIR =====");
        System.out.println("Mata Kuliah : " + mataKuliah);
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.printf("Nilai Akhir : %.1f%n", nilai_akhir);

        // tutup input scanner
        input.close();
    }
}
