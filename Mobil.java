public class Mobil {
    String plat;
    String warna;
    int tahun;

    // Constructor, memberikan nilai default.
    // tidak boleh pakai void dan tidak ada return
    // nama method = nama class

    // dalam java setelah function main dipanggil, akan mencari constructor
    public Mobil(String p, String w, int t) {
        plat = p;
        warna = w;
        tahun = t;
    }

    // Method ada 2
    // Method Setter & Getter

    // Setter -> Void, diawali set, tidak ada nilai balik
    // NOTE: Jika parameter dan variable global sama,
    // maka untuk meruju ke variable global itu pakai this
    public void setAtribut(String p, String w, int tahun) {
        plat = p;
        warna = w;
        this.tahun = tahun;
    }

    // Getter -> non Void, pakai keyword return untuk mengembalikan nilai,
    // diawali get
    public String getPlat() {
        return plat;
    }

    public String getWarna() {
        return warna;
    }

    public int getTahun() {
        return tahun;
    }

    public void infoMobil() {
        System.out.println("Plat Nomor: " + getPlat());
        System.out.println("Warna: " + getWarna());
        System.out.println("Tahun Pembuatan: " + getTahun());
    }
}
