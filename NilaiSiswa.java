public class NilaiSiswa {
    public static void main(String[] args) {
        ArrayStack nilaiSiswa = new ArrayStack(5);

        nilaiSiswa.push(90);
        nilaiSiswa.push(80);
        nilaiSiswa.push(70);
        nilaiSiswa.push(60);
        int nilai_terakhir = nilaiSiswa.pop();
        System.out.println("Nilai Terakhir: " + nilai_terakhir);
        nilaiSiswa.push(50);
        nilaiSiswa.infoStack();
        nilaiSiswa.push(100);
        nilaiSiswa.push(95);
    }
}
