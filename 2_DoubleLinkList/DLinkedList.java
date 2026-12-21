// Doubly Linked List dengan pointer dua arah (prev & next) serta penanda head dan tail.
// - Sisip (insertHead, insertTail, insertAfter, insertAt): hubungkan node via linkAfter lalu perbarui head/tail jika di ujung.
// - Hapus (deleteHead, deleteTail, deleteByData, deleteAt): lepas node via unlink dengan update ujung atau sambung prev.next & curr.next.prev.
// - Baca/cari (find, printForward, printBackward): telusuri maju lewat next dari head atau mundur lewat prev dari tail.

public class DLinkedList {
    protected DListNode head;   // node pertama
    protected DListNode tail;   // node terakhir (selalu dijaga agar menunjuk node paling belakang)

    // constructor
    public DLinkedList() {              // list kosong
        head = null;
        tail = null;
    }

    public DLinkedList(Object ob) {     // list berisi 1 data
        head = new DListNode(ob);
        tail = head;                    // satu node: head dan tail menunjuk node yang sama
    }

    // cek dan akses
    public boolean isEmpty() {
        return head == null;
    }

    public DListNode getHead() {
        return head;
    }

    public DListNode getTail() {
        return tail;
    }

    public Object retrieveHead() {
        if (head != null) {
            return head.obj;
        }
        System.out.println("Retrieving head: list is empty");
        return null;
    }

    public Object retrieveTail() {
        if (tail != null) {
            return tail.obj;
        }
        System.out.println("Retrieving tail: list is empty");
        return null;
    }

    // tambah di ujung
    public void insertHead(Object ob) {
        DListNode n = new DListNode(ob, null, head); // prev = null, next = head lama
        if (head == null) {             // list kosong: node baru sekaligus head DAN tail
            tail = n;
        } else {
            head.prev = n;              // head lama menunjuk balik ke node baru
        }
        head = n;
    }

    public void insertTail(Object ob) {
        DListNode n = new DListNode(ob, tail, null); // prev = tail lama, next = null
        if (tail == null) {             // list kosong
            head = n;
        } else {
            tail.next = n;              // tail lama menunjuk ke node baru
        }
        tail = n;                       // tail pindah ke node baru (tanpa loop)
    }

    // tambah di tengah
    // method bantu: sisipkan node baru tepat setelah 'curr'. dipakai insertAfter dan insertAt.
    private void linkAfter(DListNode curr, Object ob) {
        DListNode n = new DListNode(ob, curr, curr.next);  // prev = curr, next = node sesudah curr
        if (curr.next != null) {
            curr.next.prev = n;         // node sesudah curr menunjuk balik ke node baru
        } else {
            tail = n;                   // curr ternyata node terakhir: tail pindah ke node baru
        }
        curr.next = n;
    }

    // 1. sisipkan Sisipkan 'ob' setelah node yang berisi 'target'
    public void insertAfter(Object target, Object ob) {
        DListNode curr = findNode(target);
        if (curr == null) {
            System.out.println("Data " + target + " tidak ditemukan!");
            return;
        }
        linkAfter(curr, ob);
    }

    // 2. sisipkan 'ob' sehingga berada di indeks 'index' (mulai dari 0)
    public void insertAt(int index, Object ob) {
        if (index <= 0 || head == null) {
            insertHead(ob);
            return;
        }
        DListNode curr = head;
        for (int i = 0; i < index - 1 && curr.next != null; i++) {
            curr = curr.next;           // berhenti di node sebelum posisi tujuan (atau di node terakhir)
        }
        linkAfter(curr, ob);
    }

    // hapus
    public void deleteHead() {
        if (head == null) {
            System.out.println("Delete head: list is empty");
            return;
        }
        if (head == tail) {             // hanya 1 node: list jadi kosong
            head = null;
            tail = null;
        } else {
            head = head.next;           // geser head ke node kedua
            head.prev = null;           // node kedua kini paling depan
        }
    }

    public void deleteTail() {
        if (tail == null) {
            System.out.println("Delete tail: list is empty");
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;           // mundur satu node lewat prev (tanpa loop)
            tail.next = null;
        }
    }

    // hapus node pertama yang isinya sama dengan ob (di mana pun posisinya)
    public void deleteByData(Object ob) {
        if (head == null) {
            System.out.println("Delete: list is empty");
            return;
        }
        DListNode curr = findNode(ob);
        if (curr == null) {
            System.out.println("Data " + ob + " tidak ditemukan!");
        } else {
            unlink(curr);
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
        DListNode curr = head;
        for (int i = 0; i < index && curr != null; i++) {
            curr = curr.next;           // maju sampai node pada indeks tujuan
        }
        if (curr == null) {
            System.out.println("Indeks " + index + " di luar jangkauan!");
            return;
        }
        unlink(curr);
    }

    // method bantu: lepaskan node 'curr' dari list (3 kasus: depan, belakang, tengah)
    private void unlink(DListNode curr) {
        if (curr == head) {
            deleteHead();
        } else if (curr == tail) {
            deleteTail();
        } else {
            curr.prev.next = curr.next; // node sebelum target menunjuk ke node sesudah target
            curr.next.prev = curr.prev; // node sesudah target menunjuk balik ke node sebelum target
        }
    }

    // cari
    private DListNode findNode(Object ob) {
        DListNode curr = head;
        while (curr != null) {
            if (curr.obj.equals(ob)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    public boolean find(Object ob) {
        return findNode(ob) != null;
    }

    // tampil
    public void printForward() {
        if (head == null) {
            System.out.println("Maju   : (kosong)");
            return;
        }
        System.out.print("Maju   : null <-> ");
        DListNode curr = head;
        while (curr != null) {
            System.out.print(curr.obj + " <-> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public void printBackward() {       // dari tail mundur lewat prev
        if (tail == null) {
            System.out.println("Mundur : (kosong)");
            return;
        }
        System.out.print("Mundur : null <-> ");
        DListNode curr = tail;
        while (curr != null) {
            System.out.print(curr.obj + " <-> ");
            curr = curr.prev;
        }
        System.out.println("null");
    }
}