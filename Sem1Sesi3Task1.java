import java.util.Scanner;

public class Sem1Sesi3Task1 {
    public static void main(String[] args) {
        /*
         * SESI 3 - TUGAS KONDISI PERCABANGAN
         * Roby Ihtishama Koernia - TI26G
         */

        // 1. Soal Conan ingin mencari anggota sindikat mafia dari Sicilia.
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input data 
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan Umur: ");
        int umur = input.nextInt(); // 25. \n. \n
        input.nextLine(); 
        System.out.print("Masukkan Tempat Tinggal: ");
        String tempat_tinggal = input.nextLine(); // \n
        System.out.print("Masukkan Uang Tabungan (dollar): ");
        double tabungan = input.nextDouble();




        // analisa ciri-ciri
        String pangkat = "";
        if (umur > 40
                && (tempat_tinggal.equalsIgnoreCase("Nevada") || tempat_tinggal.equalsIgnoreCase("New York")
                        || tempat_tinggal.equalsIgnoreCase("Havana"))
                && tabungan > 10000000) {
            pangkat = "Don";
        } else if (umur >= 25 && umur <= 40
                && (tempat_tinggal.equalsIgnoreCase("New Jersey") || tempat_tinggal.equalsIgnoreCase("Manhattan")
                        || tempat_tinggal.equalsIgnoreCase("Nevada"))
                && tabungan >= 1000000 && tabungan <= 2000000) {
            pangkat = "Underboss";
        } else if (umur >= 18 && umur <= 24
                && (tempat_tinggal.equalsIgnoreCase("California") || tempat_tinggal.equalsIgnoreCase("Detroit")
                        || tempat_tinggal.equalsIgnoreCase("Boston"))
                && tabungan < 1000000) {
            pangkat = "Capo";
        }

        // Output hasil analisa
        System.out.println();
        if (!pangkat.equals("")) {
            System.out.println(nama + " kemungkinan adalah seorang anggota mafia dengan Pangkat " + pangkat + ".");
        } else {
            System.out.println(nama + " tidak mencurigakan.");
        }

        // tutup scanner
        input.close();
    }
}