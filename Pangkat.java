import java.util.Scanner;

public class Pangkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bilangan, pangkat, hasil = 1;

        System.out.print("Input bilangan: ");
        bilangan = input.nextInt();
        System.out.print("Input pangkat: ");
        pangkat = input.nextInt();

        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * bilangan;
        }

        System.out.println(bilangan + "^" + pangkat + "=" + hasil);

        input.close();
    }
}
