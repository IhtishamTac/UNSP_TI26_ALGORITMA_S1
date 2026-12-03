import java.util.Arrays;
import java.util.Scanner;

public class NilaiMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah Data ");
        int jmlData = sc.nextInt();
        int nilaiSiswa[] = new int[jmlData];
        String namaSiswa[] = new String[jmlData];

        for (int i = 0; i < jmlData; i++) {
            System.out.print("Nama Siswa:");
            namaSiswa[i] = sc.next();
            System.out.print("Nilai:");
            nilaiSiswa[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(namaSiswa));
        System.out.println(Arrays.toString(nilaiSiswa));
        System.out.println();

        int nilaiTertinggi = nilaiSiswa[0];
        for (int i = 1; i < jmlData; i++) {
            if (nilaiSiswa[i] > nilaiTertinggi) {
                nilaiTertinggi = nilaiSiswa[i];
            }
        }

        String nama = "";
        for (int i = 0; i < jmlData; i++) {
            if (nilaiSiswa[i] == nilaiTertinggi) {
                nama += ", " + namaSiswa[i];
            }
        }

        System.out.println("Siswa dengan nilai tertinggi: " + nama);
        System.out.println("Nilai Tertinggi: " + nilaiTertinggi);

        sc.close();
    }
}
