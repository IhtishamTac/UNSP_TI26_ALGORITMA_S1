import java.util.Arrays;

public class NilaiPemrograman {
    public static void main(String[] args) {
        int nilaiSiswa[] = new int[5];

        nilaiSiswa[0] = 90;
        nilaiSiswa[1] = 100;
        nilaiSiswa[2] = 80;
        nilaiSiswa[3] = 60;
        nilaiSiswa[4] = 100;

        System.out.println(nilaiSiswa[0]);
        System.out.println(nilaiSiswa[1]);
        System.out.println(nilaiSiswa[2]);
        System.out.println(nilaiSiswa[3]);
        System.out.println(nilaiSiswa[4]);

        System.out.println(Arrays.toString(nilaiSiswa));

        for (int i = 0; i < nilaiSiswa.length; i++) {
            System.out.println(nilaiSiswa[i]);
        }
    }
}
