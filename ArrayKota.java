import java.util.ArrayList;

public class ArrayKota {
    String provinsi;
    String kota;
    ArrayKota(String p, String k){
        provinsi = p;
        kota = k;
    }
    public static void main(String[] args) {
        ArrayList<String> kota = new ArrayList<>();
        kota.add("Sukabumi");
        kota.add("Bandung");
        kota.add("Jakarta");
        kota.add("Semarang");
        System.out.println(kota);

        kota.addFirst("Bogor");
        System.out.println(kota);

        kota.set(1, "Medan");
        System.out.println(kota);

        kota.remove(1); 
        System.out.println(kota);

        kota.clear();
        System.out.println(kota);

        // ArrayList<ArrayKota> kotaku = new ArrayList<>();
    }
}
