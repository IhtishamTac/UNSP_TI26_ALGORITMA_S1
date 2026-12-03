import java.util.ArrayList;
import java.util.Scanner;

public class RataRataKelasARlist {
    public static void main(String[] args) {
        ArrayList<Integer> nilai = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah Data:");
        int jmlData = sc.nextInt();

        for (int i = 1; i <= jmlData; i++) {
            System.out.print("Data ke " + i + ":");
            int nilaiSiswa = sc.nextInt();
            nilai.add(nilaiSiswa);
        }
        System.out.println(nilai);

        int total = 0;
        for (int i = 0; i < nilai.size(); i++) {
            total = total + nilai.get(i);
        }
        System.out.println("Total:" + total);
        float rata2 = total / nilai.size();
        System.out.println("Rata-rata:" + rata2);

        sc.close();
    }
}
