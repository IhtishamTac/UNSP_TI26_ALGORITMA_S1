import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka;
        int hasil = 1;

        System.out.print("Input angka faktorial: ");
        angka = input.nextInt();
        for (int i = 2; i <= angka; i++) {
            System.out.print(hasil + "*" + i);
            hasil = hasil * i;
            System.out.print("=" + hasil);
            System.out.println();
        }
        System.out.println(angka + "!=" + hasil);

        input.close();
    }
}
