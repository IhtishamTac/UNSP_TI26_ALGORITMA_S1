import java.util.Scanner;

public class Sem1Sesi2 {
    public static void main(String[] args) {
        // User input di java
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama Anda: ");
        String nama = input.nextLine();

        // User input kedua di java
        System.out.print("Masukkan Umur Anda: ");
        int umur = input.nextInt();

        System.out.println("Anda adalah " + nama + " berumur " + umur + " tahun.");

        input.close();
    }
}
