import java.util.Scanner;

public class TerminalBus {
    public static void main(String[] args) {
        String terminal[] = {
                "Sukabumi", "Cianjur", "Bandung", "Garut", "Tasik", "Ciamis", "Banjar"
        };
        Scanner sc = new Scanner(System.in);
        System.out.print("Terminal Keberangkatan: ");
        String berangkat = sc.next();
        System.out.print("Terminal Kedatangan: ");
        String datang = sc.next();

        int tarif = 50000;
        int indeksBerangkat = 0, indeksDatang = 0;
        for (int i = 0; i < terminal.length; i++) {
            if (berangkat.equals(terminal[i])) {
                indeksBerangkat = i;
            } else if (datang.equals(terminal[i])) {
                indeksDatang = i;
            }
        }

        int totalTarif = Math.abs((indeksDatang - indeksBerangkat) * tarif);
        System.out.println("Tarif dari " + berangkat + " ke " + datang);
        System.out.println("Total Tarif: " + totalTarif);

        sc.close();
    }
}
