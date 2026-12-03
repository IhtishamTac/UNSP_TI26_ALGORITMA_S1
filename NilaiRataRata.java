import java.util.Arrays;
import java.util.Scanner;

public class NilaiRataRata {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah Data ");
        int jmlData = sc.nextInt();
        int nilaiSiswa [] = new int[jmlData];
        String namaSiswa [] = new String[jmlData];
        int total = 0;

        for (int i = 0; i < jmlData; i++) {
            System.out.print("Nama Siswa:");
            namaSiswa[i] = sc.next();
            System.out.print("Nilai:");
            nilaiSiswa[i] = sc.nextInt();

            total = total + nilaiSiswa[i];
        }
        System.out.println(Arrays.toString(namaSiswa));
        System.out.println(Arrays.toString(nilaiSiswa));
        double rata2 = total / jmlData;
        System.out.println("Total Nilai :" + total);
        System.out.println("Rata Rata :" + rata2);

        sc.close();
    }
}
