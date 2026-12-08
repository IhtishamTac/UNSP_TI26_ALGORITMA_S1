public class StringStackArray {
    String data[];
    int capacity;
    int top;

    public StringStackArray(int capacity) {
        this.capacity = capacity;
        this.data = new String[capacity];
        top = -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public void push(String nilai) {
        if (isFull()) {
            System.out.println("Kapasitas sudah penuh!");
            return;
        }
        data[++top] = nilai;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public String pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Tumpukan kosong");
        }

        return data[top--];
    }

    public void infoStack() {
        if (!isEmpty()) {
            for (int i = 0; i <= top; i++) {
                System.out.print(data[i] + ",");
            }
        }
    }
}
