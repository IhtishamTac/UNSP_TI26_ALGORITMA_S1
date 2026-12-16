public class LLExample {
    private LLNode head;

    public void insertAtHead(int val) {
        LLNode newNode = new LLNode(val);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtTail(int val) {
        LLNode newNode = new LLNode(val);
        if (head == null) {
            head = newNode;
            return;
        }

        LLNode current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    public void delete(int val) {
        if (head == null) {
            System.out.println("Data kosong");
            return;
        }

        if (head.data == val) {
            head = head.next;
            System.out.println("Data Berhasil Dihapus");
            return;
        }

        LLNode current = head;
        while (current.next != null && current.next.data != val) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Data tidak ditemukan");
        } else {
            current.next = current.next.next;
            System.out.println(val + " Berhasil dihapus");
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("Tidak ada data");
            return;
        }

        LLNode current = head;
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }

        System.out.println("Null");
    }

    public void clear() {
        head = null;
    }

    public String search(int val) {
        LLNode current = head;
        while (current != null) {
            if (current.data == val) {
                return val + " ditemukan";
            }
            current = current.next;
        }

        return val + " tidak ditemukan";
    }
}
