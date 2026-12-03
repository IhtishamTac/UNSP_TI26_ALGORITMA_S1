import java.util.Scanner;

public class Sem1Sesi4Task2 {
    public static void main(String[] args) {
        /*
         * SESI 4 - TUGAS PERULANGAN
         * Roby Ihtishama Koernia - TI26G
         */

        // 2. Soal Mencari angka palindrome terdekat selanjutnya dari sebuah input.
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input angka
        System.out.print("Masukkan Angka: ");
        int angka = input.nextInt();

        // mulai pencarian dari angka setelah input
        int calon = angka + 1;
        boolean palindrome = false;

        // ulangi sampai ketemu angka palindrome
        while (!palindrome) {
            // balikkan angka calon
            int temp = calon;
            int terbalik = 0;
            while (temp > 0) {
                terbalik = (terbalik * 10) + (temp % 10);
                temp = temp / 10;
            }

            // jika sama dengan aslinya berarti palindrome
            if (terbalik == calon) {
                palindrome = true;
            } else {
                calon++;
            }
        }

        // Output hasil
        System.out.println("\nInput  : " + angka);
        System.out.println("Output : " + calon);

        // tutup scanner
        input.close();
    }
}