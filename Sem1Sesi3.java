import java.util.Scanner;

public class Sem1Sesi3 {
    public static void main(String[] args) {
        int bilangan;

        Scanner input = new Scanner(System.in);
        System.out.print("Input bilangan: ");
        bilangan = input.nextInt();

        if (bilangan % 2 == 0) {
            System.out.println("\n" + bilangan + ": Bilangan Genap");
            if (bilangan % 10 == 0) {
                System.out.println(bilangan + ": Bilangan Kelipatan 10");
            }
        } else {
            System.out.println("\n" + bilangan + ": Bilangan Ganjil");
        }

        input.close();
    }
}
