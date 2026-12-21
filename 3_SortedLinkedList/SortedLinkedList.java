public class SortedLinkedList {
    ListNode head;

    void insert(int data) {
        ListNode baru = new ListNode(data);
        ListNode sekarang = head;
        ListNode sebelum = null;

        while (sekarang != null && sekarang.data < data) {   // geser sampai ketemu angka yang lebih besar
            sebelum = sekarang;
            sekarang = sekarang.next;
        }

        if (sebelum == null) {         // tidak ada yang digeser: taruh paling depan
            baru.next = head;
            head = baru;
        } else {                       // taruh di antara 'sebelum' dan 'sekarang'
            baru.next = sekarang;
            sebelum.next = baru;
        }
    }

    void delete(int data) {
        ListNode sekarang = head;
        ListNode sebelum = null;

        while (sekarang != null && sekarang.data != data) {  // geser sampai ketemu angka yang dicari
            sebelum = sekarang;
            sekarang = sekarang.next;
        }

        if (sekarang == null) {        // sampai habis, angkanya tidak ada
            System.out.println("Data " + data + " tidak ditemukan!");
        } else if (sebelum == null) {  // angkanya paling depan
            head = sekarang.next;
        } else {                       // angkanya di tengah atau belakang
            sebelum.next = sekarang.next;
        }
    }

    void display() {
        ListNode sekarang = head;
        while (sekarang != null) {
            System.out.print(sekarang.data + " -> ");
            sekarang = sekarang.next;
        }
        System.out.println("kosong");
    }
}