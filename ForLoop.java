public class ForLoop {
    public static void main(String[] args) {
        // print 1-10
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + ",");
        }
        System.out.println();
        // print 10-1
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + ",");
        }
        System.out.println();
        // print 10-1
        for (int i = 1; i <= 10; i++) {
            System.out.print(11 - i + ",");
        }
        System.out.println();
        // print 10,20...
        for (int i = 10; i <= 100; i += 10) {
            System.out.print(i + ",");
        }
        System.out.println();
        for (int i = 1; i <= 10; i++) {
            System.out.print(i * 10 + ",");
        }
        System.out.println();
        // 1,-2,3,-4,5,-6
        int tanda = 1;
        for (int i = 1; i <= 10; i++) {
            System.out.print(i * tanda + ",");
            tanda = tanda * -1;
        }
    }
}
