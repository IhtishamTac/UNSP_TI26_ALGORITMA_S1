public class AntreanCafe {
    public static void main(String[] args) {
        TestFifo stack = new TestFifo(5);

        stack.insert(7);
        stack.insert(2);
        stack.insert(3);
        // System.out.println("\nIsi Antrian:");
        // stack.infoStack();

        stack.insert(4);
        stack.insert(4);
        stack.insert(4);
        stack.insert(5);

        System.out.println("\nIsi Antrian:");
        stack.infoStack();

        System.out.println();
        System.out.println("Remove elemen: " + stack.remove());
        System.out.println("Isi Antrian setelah remove:");
        stack.infoStack();
    }
}
