public class LinkedList {
    protected ListNode head;   // node pertama. Single linked list: HANYA head, tidak ada tail.
                               // protected: dapat diakses class ini, turunannya, dan satu package.

    // -constructor
    public LinkedList() {                  // list kosong
        head = null;
    }

    public LinkedList(Object ob) {         // list berisi 1 data
        head = new ListNode(ob);
    }

    // cek dan akses
    public boolean isEmpty() {
        return head == null;
    }

    public ListNode getHead() {
        return head;
    }

    public Object retrieveHead() {         // baca isi head tanpa menghapus
        if (head != null) {
            return head.obj;
        }
        System.out.println("Retrieving head: list is empty");
        return null;
    }

    // tambah di ujung
    public void insertHead(Object ob) {
        head = new ListNode(ob, head);     // node baru menunjuk head lama, lalu menjadi head baru
    }

    public void insertTail(Object ob) {
        if (head == null) {
            head = new ListNode(ob);
            return;
        }
        ListNode curr = head;
        while (curr.next != null) {        // tanpa tail, ujung harus dicari dengan loop
            curr = curr.next;
        }
        curr.next = new ListNode(ob);
    }

    // tambah di tengah
    // 1. sisipkan 'ob' setelah node yang berisi 'target'
    public void insertAfter(Object target, Object ob) {
        ListNode curr = head;
        while (curr != null && !curr.obj.equals(target)) {
            curr = curr.next;
        }
        if (curr == null) {
            System.out.println("Data " + target + " tidak ditemukan!");
            return;
        }
        curr.next = new ListNode(ob, curr.next);   // sambung ke belakang dulu, baru dikaitkan dari depan
    }

    // 2. sisipkan 'ob' sehingga berada di indeks 'index' (mulai dari 0)
    public void insertAt(int index, Object ob) {
        if (index <= 0 || head == null) {          // posisi depan, atau list kosong
            insertHead(ob);
            return;
        }
        ListNode curr = head;
        for (int i = 0; i < index - 1 && curr.next != null; i++) {
            curr = curr.next;                      // berhenti di node SEBELUM posisi tujuan (atau di node terakhir)
        }
        curr.next = new ListNode(ob, curr.next);
    }

    // hapus
    public void deleteHead() {
        if (head == null) {
            System.out.println("Delete head: list is empty");
            return;
        }
        head = head.next;
    }

    public void deleteTail() {
        if (head == null) {
            System.out.println("Delete tail: list is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        ListNode curr = head;
        while (curr.next.next != null) {           // berhenti di node SEBELUM terakhir
            curr = curr.next;
        }
        curr.next = null;
    }

    // hapus node pertama yang isinya sama dengan ob (di mana pun posisinya)
    public void deleteByData(Object ob) {
        if (head == null) {
            System.out.println("Delete: list is empty");
            return;
        }
        if (head.obj.equals(ob)) {                 // equals(), bukan ==, karena obj adalah Object
            head = head.next;
            return;
        }
        ListNode curr = head;
        while (curr.next != null && !curr.next.obj.equals(ob)) {
            curr = curr.next;
        }
        if (curr.next == null) {
            System.out.println("Data " + ob + " tidak ditemukan!");
        } else {
            curr.next = curr.next.next;            // lompati node target
        }
    }

    // hapus node pada indeks tertentu (mulai dari 0)
    public void deleteAt(int index) {
        if (head == null) {
            System.out.println("Delete at: list is empty");
            return;
        }
        if (index < 0) {
            System.out.println("Indeks " + index + " tidak valid!");
            return;
        }
        if (index == 0) {
            deleteHead();
            return;
        }
        ListNode curr = head;
        for (int i = 0; i < index - 1 && curr.next != null; i++) {
            curr = curr.next;                      // berhenti di node SEBELUM yang dihapus
        }
        if (curr.next == null) {                   // indeks melebihi panjang list
            System.out.println("Indeks " + index + " di luar jangkauan!");
            return;
        }
        curr.next = curr.next.next;
    }

    // cari dan tampil
    public boolean find(Object ob) {
        ListNode curr = head;
        while (curr != null) {
            if (curr.obj.equals(ob)) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public void printList() {
        if (head == null) {
            System.out.println("LinkedList: (kosong)");
            return;
        }
        System.out.print("LinkedList: ");
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.obj + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
}