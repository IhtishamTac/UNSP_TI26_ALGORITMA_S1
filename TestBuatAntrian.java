public class TestBuatAntrian {
    public static void main(String[] args) {
        TestClassAntrian antri = new TestClassAntrian(5);

        antri.tambahAntrian(10);
        antri.tambahAntrian(20);
        antri.tambahAntrian(30);
        antri.tambahAntrian(40);

        antri.showAntrian();
        antri.majukanAntrian();
        antri.showAntrian();
    }
}
