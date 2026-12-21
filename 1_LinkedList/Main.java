public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList(10);
        list.insertTail(20);
        list.insertTail(30);
        list.printList();

        list.insertHead(5);
        list.printList();

        System.out.println("Head    : " + list.retrieveHead());
        System.out.println("Ada 20? : " + list.find(20));
        System.out.println("Ada 99? : " + list.find(99));

        System.out.println("-- insert di tengah --");
        list.insertAfter(20, 25);
        list.printList();
        list.insertAfter(30, 35);
        list.printList();
        list.insertAfter(99, 1);
        list.insertAt(2, 15);
        list.printList();
        list.insertAt(0, 1);
        list.printList();
        list.insertAt(99, 40);
        list.printList();

        System.out.println("-- hapus --");
        list.deleteByData(20);
        list.printList();
        list.deleteAt(3);
        list.printList();
        list.deleteAt(0);
        list.printList();
        list.deleteAt(99);
        list.deleteAt(-1);
        list.deleteHead();
        list.printList();
        list.deleteTail();
        list.printList();
        list.deleteByData(99);

        System.out.println("-- tipe Object: String --");
        LinkedList kata = new LinkedList("Halo");
        kata.insertTail("Dunia");
        kata.insertAfter("Halo", "Indah");
        kata.printList();

        System.out.println("-- list kosong --");
        LinkedList kosong = new LinkedList();
        kosong.deleteHead();
        kosong.deleteTail();
        kosong.deleteAt(0);
        kosong.printList();
        kosong.retrieveHead();
        kosong.insertAt(3, 7);
        kosong.printList();
    }
}