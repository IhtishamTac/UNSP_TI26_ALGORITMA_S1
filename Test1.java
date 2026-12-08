import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        // SHOWROOM MOBIL MEMBAGI TEMPAT UNTUK MOBIL, MENJADI 3 GROUP
        // GROUP 1 : MOBIL WARNA MERAH
        // GROUP 2 : MOBIL WARNA BIRU
        // GROUP 3 : MOBIL WARNA HITAM

        String warna_mobil = "putih";

        switch (warna_mobil) {
            case "merah":
                System.out.println("Mobil warna merah berada di group 1");
                break;
            case "biru":
                System.out.println("Mobil warna biru berada di group 2");
                break;
            case "hitam":
                System.out.println("Mobil warna hitam berada di group 3");
                break;
            case "putih":
                System.out.println("Mobil warna putih berada di group 4");
                break;

            default:
                System.out.println("Mobil warna " + warna_mobil + " tidak berada di group manapun");
                break;
        }

    }
}
