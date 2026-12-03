import java.util.Arrays;
import java.util.Scanner;

public class LiveCodingArrayPerpustakaan {
    public static void main(String[] args) {
        int[] rakBuku = {
                105, 0, 204, 0, 103, 301
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("Input Buku yang ingin dicari: ");
        int idBuku = sc.nextInt();

        for (int i = 0; i < rakBuku.length - 1; i++) {
            if (idBuku == rakBuku[i]) {
                System.out.println("Id buku ada pada index: " + i);
            }
        }

        int[] tempRak = new int[6];
        int bawah = 0;
        int atas = 5;
        for (int i = 0; i < rakBuku.length - 1; i++) {
            if (rakBuku[i] == 0) {
                tempRak[atas] = rakBuku[i];
                atas--;
            }else if(rakBuku[i] > 0){
                tempRak[bawah] = rakBuku[i];
                bawah++;
            }

        }

        System.out.print(Arrays.toString(tempRak));
        // System.out.print(Arrays.toString(rakBuku));

        sc.close();
    }
}
