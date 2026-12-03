import java.util.Scanner;

public class MatrikIdentitas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Isikan Dimensi Matriks: ");
        int dimensi = sc.nextInt();
        int matriks[][] = new int[dimensi][dimensi];

        for (int i = 0; i < dimensi; i++) {
            for (int j = 0; j < dimensi; j++) {
                if (i == j) {
                    matriks[i][j] = 1;
                } else {
                    matriks[i][j] = 0;
                }
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
