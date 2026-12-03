import javax.swing.JOptionPane;

public class PenjumlahanMatrix {
    public static void main(String[] args) {
        int baris = Integer.parseInt(JOptionPane.showInputDialog("Jumlah Baris"));
        int kolom = Integer.parseInt(JOptionPane.showInputDialog("Jumlah Kolom"));
        int matA[][] = new int[baris][kolom];
        int matB[][] = new int[baris][kolom];
        int matHasil[][] = new int[baris][kolom];

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                matA[i][j] = Integer.parseInt(JOptionPane.showInputDialog("A:Baris " + i + ",Kolom " + j));
                System.out.print(matA[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("+");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                matB[i][j] = Integer.parseInt(JOptionPane.showInputDialog("B:Baris " + i + ",Kolom " + j));
                System.out.print(matB[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("=");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                matHasil[i][j] = matA[i][j] + matB[i][j];
                System.out.print(matHasil[i][j] + " ");
            }
            System.out.println();
        }
    }
}
