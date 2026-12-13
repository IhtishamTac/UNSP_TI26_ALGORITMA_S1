public class AntrianTiket {
    public static void main(String[] args) {
        ClassAntrian antri = new ClassAntrian(5);

        antri.insert("1");
        antri.insert("2");
        antri.insert("3");
        antri.insert("4");
        antri.insert("5");
        
        System.out.println("Info Antrian");
        antri.infoAntrian();

        antri.remove();
        antri.infoAntrian();
        antri.remove();
        antri.remove();
        antri.infoAntrian();

    }
}
