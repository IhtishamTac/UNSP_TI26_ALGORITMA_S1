import java.util.Scanner;

public class Sem1Sesi2Task3 {
    public static void main(String[] args) {
        /*
         * SESI 2 - TUGAS VARIABEL DAN TIPE DATA
         * Roby Ihtishama Koernia - TI26G
         */

        // 3. Soal Berbagi Tagihan Makan Bareng (Split Bill)
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input data tagihan
        System.out.print("Masukkan Total Pesanan (Rp): ");
        int total_pesanan = input.nextInt();
        System.out.print("Masukkan Persentase Biaya Layanan (%): ");
        float persen_layanan = input.nextFloat();
        System.out.print("Masukkan Uang Tip (Rp): ");
        int uang_tip = input.nextInt();
        System.out.print("Masukkan Jumlah Orang: ");
        int jumlah_orang = input.nextInt();

        // Hitung tagihan
        float biaya_layanan = total_pesanan * (persen_layanan / 100); // % didesimalkan
        float total_tagihan = total_pesanan + biaya_layanan + uang_tip;
        float bayar_per_orang = total_tagihan / jumlah_orang;

        // Output hasil
        System.out.println("\n===== SPLIT BILL =====");
        System.out.printf("Total Pesanan   : Rp %d%n", total_pesanan);
        System.out.printf("Biaya Layanan   : Rp %.0f%n", biaya_layanan);
        System.out.printf("Uang Tip        : Rp %d%n", uang_tip);
        System.out.printf("Total Tagihan   : Rp %.0f%n", total_tagihan);
        System.out.println("Jumlah Orang    : " + jumlah_orang);
        System.out.printf("Bayar Per Orang : Rp %.0f%n", bayar_per_orang);

        // tutup input scanner
        input.close();
    }
}
