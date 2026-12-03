import java.util.ArrayList;

public class ObjectMobil {
    public static void main(String[] args) {
        Mobil car = new Mobil("F 2339 FAS", "BIRU", 2000); // initial value untuk constructor
        // car.setAtribut("F 2251 SAF", "MERAH", 2025);
        car.infoMobil();

        ArrayList <Mobil> arrMobil = new ArrayList<>();
        arrMobil.add(new Mobil("B 3324 ZXC", "HIJAU", 2022));
        arrMobil.add(new Mobil("B 2232 ZDC", "UNGU", 2023));

        arrMobil.get(1).infoMobil();
        arrMobil.get(0).infoMobil();
    }
}
