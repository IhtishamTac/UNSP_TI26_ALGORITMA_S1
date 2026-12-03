import java.util.Scanner;

public class Sem1Sesi3_3 {
    public static void main(String[] args) {
        /*
         * Aritmatika menggunakan switch case
         */

        int b_1, b_2;
        double result = 0;
        String operator;

        Scanner input = new Scanner(System.in);
        System.out.print("Isikan Bilangan 1: ");
        b_1 = input.nextInt();
        System.out.print("Isikan Bilangan 2: ");
        b_2 = input.nextInt();
        System.out.print("Pilih Operator (+,-,*,/,%): ");
        operator = input.next();

        switch (operator) {
            case "+":
                result = b_1 + b_2;
                System.out.println("\n" + b_1 + " " + operator + " " + b_2 + " = " + result);
                break;
            case "-":
                result = b_1 - b_2;
                System.out.println("\n" + b_1 + " " + operator + " " + b_2 + " = " + result);
                break;
            case "*":
                result = b_1 * b_2;
                System.out.println("\n" + b_1 + " " + operator + " " + b_2 + " = " + result);
                break;
            case "/":
                result = b_1 / b_2;
                System.out.println("\n" + b_1 + " " + operator + " " + b_2 + " = " + result);
                break;
            case "%":
                result = b_1 % b_2;
                System.out.println("\n" + b_1 + " " + operator + " " + b_2 + " = " + result);
                break;

            default:
                System.out.println("Operator Anda Salah!");
                break;
        }

        input.close();
    }
}
