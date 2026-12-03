import java.util.ArrayList;
import java.util.Scanner;

public class DataMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> mhs = new ArrayList<>();
        boolean isStart = true;
        do {
            System.out.println("=====================");
            System.out.println("1. Tambah Data");
            System.out.println("2. Lihat Data");
            System.out.println("3. Hapus Data");
            System.out.println("4. Cari Data");
            System.out.println("5. Keluar Program");
            System.out.println("=====================");
            System.out.println("Pilih Menu:");
            int menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.print("Nama: ");
                    String nama = sc.next();
                    mhs.add(nama);
                    break;
                case 2:
                    System.out.println(mhs);
                    break;
                case 3:
                    System.out.print("Nama: ");
                    String cariNama = sc.next();
                    int index = -1;
                    for (int i = 0; i < mhs.size(); i++) {
                        if (cariNama.equals(mhs.get(i))) {
                            index = i;
                        }
                    }
                    if (index >= 0) {
                        mhs.remove(index);
                    } else {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;
                case 4:
                    System.out.print("Nama: ");
                    String finNama = sc.next();
                    int finIndex = -1;
                    for (int i = 0; i < mhs.size(); i++) {
                        if (finNama.equals(mhs.get(i))) {
                            finIndex = i;
                        }
                    }
                    if (finIndex >= 0) {
                        System.out.println("Data ditemukan pada index ke-" + finIndex);
                    } else {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;
                case 5:
                    isStart = false;
                    break;

                default:
                    System.out.println("Isi hanya 1-5");
                    break;
            }
        } while (isStart);

        sc.close();
    }
}
