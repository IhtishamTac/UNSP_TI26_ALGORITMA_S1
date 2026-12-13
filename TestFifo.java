public class TestFifo {
    int data[];
    int capacity;
    int top;

    public TestFifo(int capacity) {
        this.data = new int[capacity];
        this.capacity = capacity;
        this.top = 0;
    }

    public boolean isFull() {
        return top == capacity;
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public void insert(int nilai) {
        if (isFull()) {
            System.out.println("Antrian penuh");
            return;
        }
        data[top] = nilai;
        top++;
    }

    public int remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Antrean kosong");
        }
        int nilai = data[0];
        for (int i = 0; i < top - 1; i++) {
            data[i] = data[i + 1];
        }
        top--;
        return nilai;
    }

    public void infoStack() {
        if (!isEmpty()) {
            for (int i = 0; i < top; i++) {
                System.out.print(data[i] + ",");
            }
        }
        System.out.println();
    }
}
