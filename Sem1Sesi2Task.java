import java.util.Scanner;

public class Sem1Sesi2Task {
    public static void main(String[] args) {
        /*
         * SESI 2 - TUGAS VARIABEL DAN TIPE DATA
         * Roby Ihtishama Koernia - TI26G
         */

        // 1. Soal Kasir Kedai Kopi Sederhana
        // import scanner terlebih dahulu
        Scanner input = new Scanner(System.in);

        // input nama pelanggan dan jumlah pembelian
        System.out.print("Masukkan Nama Pelanggan: ");
        String NamaPelanggan = input.nextLine();
        System.out.print("Masukkan Jumlah Pembelian Kopi: ");
        int BeliKopi = input.nextInt();
        System.out.print("Masukkan Jumlah Pembelian Donat: ");
        int BeliDonat = input.nextInt();

        // pertanyaan tumbler, diskon hanya berlaku jika membeli kopi
        System.out.print("Pembeli membawa tumbler sendiri? (bawa/tidak): ");
        String jawab = input.next();
        boolean bawaTumbler = jawab.equalsIgnoreCase("bawa") && BeliKopi > 0; // bawa = true, tidak = false

        // Deklarasi Harga Menu dan diskon
        int harga_donat = 5000;
        int harga_kopi_susu_gula_aren = 18500;
        int diskon_tumbler = 2000;
        float ppn = (float) 0.11; // 11% PPN didesimalkan jadi 0.11

        // Hitung total harga
        int harga_beli = (BeliKopi * harga_kopi_susu_gula_aren) + (BeliDonat * harga_donat);
        int harga_pajak = (int) (harga_beli * ppn);
        // jika bawa tumbler, diskon berlaku, jika tidak diskon 0
        int harga_diskon = bawaTumbler ? diskon_tumbler : 0;
        int harga_total = harga_beli + harga_pajak - harga_diskon;

        // Output struk belanja
        System.out.println("\n===== STRUK BELANJA =====");
        System.out.println("Nama Pelanggan: " + NamaPelanggan);
        System.out.println("-------------------------");
        System.out.print(BeliKopi > 0 ? "Kopi Susu Gula Aren x" + BeliKopi + " = Rp " + (BeliKopi * harga_kopi_susu_gula_aren) + "\n" : "");
        System.out.print(BeliDonat > 0 ? "Donat x" + BeliDonat + " = Rp " + (BeliDonat * harga_donat) + "\n" : "");
        System.out.println("-------------------------");
        System.out.println("Total Belanja: Rp " + harga_beli);
        System.out.println("PPN 11%: Rp " + harga_pajak);
        System.out.print(bawaTumbler ? "Diskon Tumbler: -Rp " + diskon_tumbler + "\n" : "");
        System.out.println("Total Bayar: Rp " + harga_total);

        // tutup input scanner
        input.close();
    }
}