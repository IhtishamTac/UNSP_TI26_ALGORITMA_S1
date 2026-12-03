
public class Bioskop {
    public static void main(String[] args) {
        String kursi[] = {
                "L", "P", "L", "L", "P", "L", "L", "P"
        };
        int total = 0;

        for (int x = 0; x < kursi.length - 1; x++) {
            if (!kursi[x].equals(kursi[x + 1])) {
                total = total + 1;
            }
        }

        System.out.println("Total Kemungkinan Pasangan: " + total);
    }
}
