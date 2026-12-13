public class ClassAntrian {
    String data[];
    int capacity;
    int rear;

    public ClassAntrian(int capacity) {
        this.data = new String[capacity];
        this.capacity = capacity;
        this.rear = 0;
    }

    public boolean isFull() {
        return rear == capacity;
    }

    public boolean isEmpty() {
        return rear == 0;
    }

    public void insert(String nilai) {
        if (isFull()) {
            System.out.println("Antrean sudah penuh");
            return;
        }
        data[rear] = nilai;
        rear++; 
    }

    public String remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Antrean kosong");
        }
        String nilai = data[0];
        for (int i = 0; i < rear - 1; i++) {
            data[i] = data[i + 1];
        }
        rear--;
        return nilai;
    }

    public void infoAntrian() {
        if (!isEmpty()) {
            for (int i = 0; i < rear; i++) {
                System.out.print(data[i] + ",");
            }
        }
        System.out.println();
    }
}
