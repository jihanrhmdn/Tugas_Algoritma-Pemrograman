public class Main {
    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList(10);
        list.insertTail(20);
        list.insertTail(30);
        list.printList();

        list.insertHead(5);
        list.printList();

        System.out.println("Head    : " + list.retrieveHead());
        System.out.println("Tail    : " + list.retrieveTail());
        System.out.println("Ada 20? : " + list.find(20));
        System.out.println("Ada 99? : " + list.find(99));
        System.out.println("tail.next == head ? " + (list.getTail() != null && list.getTail().next == list.getHead()));

        System.out.println("-- insert di tengah --");
        list.insertAfter(20, 25);
        list.printList();
        list.insertAfter(30, 35);       // setelah tail: tail harus ikut pindah
        list.printList();
        System.out.println("Tail    : " + list.retrieveTail());
        list.insertAfter(99, 1);
        list.insertAt(2, 15);
        list.printList();
        list.insertAt(0, 1);
        list.printList();
        list.insertAt(99, 40);
        list.printList();
        System.out.println("Tail    : " + list.retrieveTail());
        System.out.println("tail.next == head ? " + (list.getTail() != null && list.getTail().next == list.getHead()));

        System.out.println("-- hapus --");
        list.deleteByData(20);          // di tengah
        list.printList();
        list.deleteByData(40);          // di tail
        list.printList();
        System.out.println("Tail    : " + list.retrieveTail());
        list.deleteAt(3);               // di tengah
        list.printList();
        list.deleteAt(0);               // di depan
        list.printList();
        list.deleteAt(4);               // indeks terakhir (list sisa 5 node: indeks 4)
        list.printList();
        System.out.println("Tail    : " + list.retrieveTail());
        list.deleteAt(99);
        list.deleteAt(-1);
        list.deleteHead();
        list.deleteTail();
        list.printList();
        list.deleteByData(99);
        System.out.println("tail.next == head ? " + (list.getTail() != null && list.getTail().next == list.getHead()));

        System.out.println("-- list kosong --");
        CircularLinkedList kosong = new CircularLinkedList();
        kosong.deleteHead();
        kosong.deleteTail();
        kosong.deleteAt(0);
        kosong.printList();
        kosong.retrieveHead();
        kosong.retrieveTail();
        kosong.insertAt(3, 7);
        kosong.printList();
        System.out.println("Head    : " + kosong.retrieveHead() + " | Tail    : " + kosong.retrieveTail()
                + " | tail.next == head ? " + (kosong.getTail() != null && kosong.getTail().next == kosong.getHead()));
    }
}