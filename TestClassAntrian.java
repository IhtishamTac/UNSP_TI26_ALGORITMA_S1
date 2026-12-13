public class TestClassAntrian {
    int data[]; // [1], [2], [3]
    int kapasitas;
    int jml_antrian;

    public TestClassAntrian(int kapasitas) { // 5
        this.data = new int[kapasitas]; // 5
        this.kapasitas = kapasitas; // 5
        this.jml_antrian = 0;
    }

    public boolean isFull() {
        return jml_antrian == kapasitas; // 0 == 5 : True atau False
    }

    public boolean isEmpty() {
        return jml_antrian == 0; // 0 == 0 : True atau False
    }

    public void tambahAntrian(int nilai) {
        if (isFull()) {
            System.out.println("Antrian Pennuh!");
            return;
        }
        data[jml_antrian] = nilai;
        jml_antrian++;
    }

    public void majukanAntrian(){
        if (isEmpty()) {
            System.out.println("Antrian Masih Kosong!");
            return;
        }
        for(
            int i = 0;
            i < jml_antrian - 1; 
            i++
        ){
            data[i] = data[i + 1];
        }
        jml_antrian--;
    }

    public void showAntrian() {
        if (!isEmpty()) {
            for (int i = 0; i < jml_antrian; i++) {
                System.out.print(data[i] + ", ");
            }
        }
        System.out.println();
    }
}
