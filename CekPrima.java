import java.util.Scanner;

public class CekPrima {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bilangan, faktor = 0;

        System.out.print("Input bilangan: ");
        bilangan = input.nextInt();

        for (int i = 1; i <= bilangan; i++) {
            if (bilangan % i == 0) {
                faktor = faktor + 1;
            }
        }

        if (faktor == 2) {
            System.out.println(bilangan + " adalah bilangan Prima");
        } else {
            System.out.println(bilangan + " adalah bukan Prima");
        }

        input.close();
    }
}
