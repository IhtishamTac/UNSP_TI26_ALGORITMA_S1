import java.util.Scanner;

public class SPalindromeStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan kata/kalimat: ");
        String teks = sc.nextLine();

        StringStackArray stack = new StringStackArray(teks.length());

        // Push tiap karakter ke array stack
        for (int i = 0; i < teks.length(); i++) {
            stack.push(String.valueOf(teks.charAt(i)));
        }

        // Pop semua karakter -> hasilnya terbalik (LIFO)
        String terbalik = "";
        while (!stack.isEmpty()) {
            terbalik += stack.pop();
        }

        String asli = teks.replace(" ", "").toLowerCase();
        String balik = terbalik.replace(" ", "").toLowerCase();

        if (asli.equals(balik)) {
            System.out.println(teks + " adalah palindrom");
        } else {
            System.out.println(teks + " bukan palindrom");
        }

        sc.close();
    }
}