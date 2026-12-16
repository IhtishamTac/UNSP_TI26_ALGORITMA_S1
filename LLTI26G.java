public class LLTI26G {
    public static void main(String[] args) {
        LLExample nilai = new LLExample();
        nilai.insertAtHead(80);

        nilai.insertAtTail(90);
        nilai.insertAtTail(75);
        nilai.insertAtHead(100);

        nilai.display();
        // nilai.delete(70);
        // nilai.delete(100);
        // nilai.display();
        System.out.println(nilai.search(80));
        System.out.println(nilai.search(830));
        // nilai.clear();
        // nilai.display();

    }
}
