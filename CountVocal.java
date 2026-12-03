import java.util.Scanner;

public class CountVocal {
    public static void main(String[] args) {
        // menghitung huruf vocal AIUEO
        String kalimat;
        int p_kalimat;
        int th_A = 0,
            th_I = 0,
            th_U = 0,
            th_E = 0,
            th_O = 0;

        Scanner input = new Scanner(System.in);
        System.out.print("Input Kalimat: ");
        kalimat = input.nextLine();

        p_kalimat = kalimat.length();
        for (int i = 0; i < p_kalimat; i++) {
            char huruf = kalimat.toUpperCase().charAt(i);
            switch (huruf) {
                case 'A':
                    th_A++;
                    break;
                case 'I':
                    th_I++;
                    break;
                case 'U':
                    th_U++;
                    break;
                case 'E':
                    th_E++;
                    break;
                case 'O':
                    th_O++;
                    break;

                default:
                    break;
            }
        }

        System.out.println("\n==============================================");
        System.out.println("Total A: " + th_A);
        System.out.println("Total I: " + th_I);
        System.out.println("Total U: " + th_U);
        System.out.println("Total E: " + th_E);
        System.out.println("Total O: " + th_O);

        input.close();
    }
}
