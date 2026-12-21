public class Main {
    public static void main(String[] args) {
        DLinkedList list = new DLinkedList(10);
        list.insertTail(20);
        list.insertTail(30);
        list.printForward();
        list.printBackward();

        list.insertHead(5);
        list.printForward();

        System.out.println("Head    : " + list.retrieveHead());
        System.out.println("Tail    : " + list.retrieveTail());
        System.out.println("Ada 20? : " + list.find(20));
        System.out.println("Ada 99? : " + list.find(99));

        System.out.println("-- insert di tengah --");
        list.insertAfter(20, 25);
        list.printForward();
        list.printBackward();
        list.insertAfter(30, 35);       // setelah node terakhir: tail harus ikut pindah
        list.printForward();
        list.printBackward();
        System.out.println("Tail    : " + list.retrieveTail());
        list.insertAfter(99, 1);
        list.insertAt(2, 15);
        list.printForward();
        list.printBackward();
        list.insertAt(0, 1);
        list.printForward();
        System.out.println("Head    : " + list.retrieveHead());
        list.insertAt(99, 40);
        list.printForward();
        list.printBackward();
        System.out.println("Tail    : " + list.retrieveTail());

        System.out.println("-- hapus --");
        list.deleteByData(20);
        list.printForward();
        list.printBackward();
        list.deleteAt(3);               // di tengah
        list.printForward();
        list.printBackward();
        list.deleteAt(0);               // di depan
        list.printForward();
        list.deleteAt(5);               // indeks terakhir (list sisa 6 node: indeks 5)
        list.printForward();
        list.printBackward();
        System.out.println("Tail    : " + list.retrieveTail());
        list.deleteAt(99);
        list.deleteAt(-1);
        list.deleteHead();
        list.deleteTail();
        list.printForward();
        list.printBackward();
        list.deleteByData(99);

        System.out.println("-- list kosong --");
        DLinkedList kosong = new DLinkedList();
        kosong.deleteHead();
        kosong.deleteTail();
        kosong.deleteAt(0);
        kosong.printForward();
        kosong.printBackward();
        kosong.retrieveHead();
        kosong.retrieveTail();
        kosong.insertAt(3, 7);
        kosong.printForward();
        kosong.printBackward();
        System.out.println("Head    : " + kosong.retrieveHead() + " | Tail    : " + kosong.retrieveTail());
    }
}