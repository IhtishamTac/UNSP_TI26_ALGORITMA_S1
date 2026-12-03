import java.util.Scanner;

public class TebakAngka {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        String angka;
        int hasil;
        int total = 0;

        System.out.print("Isi angka: ");
        angka = inp.next();

        for (int i = 0; i < angka.length(); i++) {
            String sb_angka = angka.substring(i, i + 1);
            total = total + Integer.parseInt(sb_angka);
        }
        hasil = Integer.parseInt(angka) - total;

        System.out.println("Total: " + hasil);

        inp.close();
    }
}
