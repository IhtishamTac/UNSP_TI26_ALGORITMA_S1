import java.util.Scanner;

public class Sem1Sesi4Task1 {
    public static void main(String[] args) {
        /*
         * SESI 4 - TUGAS PERULANGAN
         * Roby Ihtishama Koernia - TI26G
         */

        // 1. Soal Mengetahui sebuah kata termasuk palindrome atau bukan.
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Kata/Kalimat: ");
        String kata = input.nextLine();

        String kata_bersih = kata.replace(" ", "").toLowerCase(); 

        String terbalik = "";
        for (int i = kata_bersih.length() - 1; i >= 0; i--) {
            terbalik += kata_bersih.charAt(i);
        }

        System.out.println();
        if (kata_bersih.equals(terbalik)) {
            System.out.println(kata + " : palindrome");
        } else {
            System.out.println(kata + " : bukan palindrome");
        }

        // tutup scanner
        input.close();
    }
}