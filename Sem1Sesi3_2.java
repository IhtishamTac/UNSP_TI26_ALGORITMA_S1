import java.util.Scanner;

public class Sem1Sesi3_2 {
    public static void main(String[] args) {
        /*
         * Perhitungan range nilai
         */

        int nilai;
        String huruf = "";

        Scanner input = new Scanner(System.in);
        System.out.print("Isikan Nilai: ");
        nilai = input.nextInt();

        if (nilai >= 85 && nilai <= 100) {
            huruf = "A";
        } else if (nilai >= 73 && nilai <= 84) {
            huruf = "B";
        } else if (nilai >= 65 && nilai <= 72) {
            huruf = "C";
        } else if (nilai >= 50 && nilai <= 64) {
            huruf = "D";
        } else if (nilai >= 0 && nilai <= 49) {
            huruf = "E";
        } else {
            huruf = "Nilai tidak valid, input => 0-100";
        }

        System.out.println(nilai + " adalah " + huruf);

        input.close();
    }
}
