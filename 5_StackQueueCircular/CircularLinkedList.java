public class CircularLinkedList {
    protected CListNode head;   // node pertama
    protected CListNode tail;   // node terakhir. Selalu berlaku: tail.next == head (inilah "melingkar"-nya)

    // ---------- CONSTRUCTOR ----------
    public CircularLinkedList() {          // list kosong
        head = null;
        tail = null;
    }

    public CircularLinkedList(Object ob) { // list berisi 1 data
        head = new CListNode(ob);
        tail = head;                       // satu node: head dan tail sama
        tail.next = head;                  // node satu-satunya menunjuk dirinya sendiri
    }

    // ---------- PENGECEKAN & AKSES ----------
    public boolean isEmpty() {
        return head == null;
    }

    public CListNode getHead() {
        return head;
    }

    public CListNode getTail() {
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

    // ---------- TAMBAH DI UJUNG ----------
    public void insertHead(Object ob) {
        CListNode n = new CListNode(ob);
        if (head == null) {        // list kosong
            head = n;
            tail = n;
            n.next = n;            // menunjuk dirinya sendiri
        } else {
            n.next = head;         // node baru menunjuk head lama
            head = n;              // head pindah ke node baru
            tail.next = head;      // PENTING: tail harus menunjuk head yang baru, supaya tetap melingkar
        }
    }

    public void insertTail(Object ob) {
        CListNode n = new CListNode(ob);
        if (head == null) {
            head = n;
            tail = n;
            n.next = n;
        } else {
            tail.next = n;         // tail lama menunjuk node baru
            tail = n;              // tail pindah ke node baru
            tail.next = head;      // node baru menutup lingkaran: menunjuk ke head
        }
    }

    // ---------- TAMBAH DI TENGAH ----------
    // (1) Sisipkan 'ob' SETELAH node yang berisi 'target'
    public void insertAfter(Object target, Object ob) {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        CListNode curr = head;
        do {                               // do-while karena melingkar
            if (curr.obj.equals(target)) {
                CListNode n = new CListNode(ob);
                n.next = curr.next;        // jika target = tail, curr.next = head, jadi lingkaran tetap utuh
                curr.next = n;
                if (curr == tail) {
                    tail = n;              // target adalah tail: tail pindah ke node baru
                }
                return;
            }
            curr = curr.next;
        } while (curr != head);            // berhenti saat kembali ke awal
        System.out.println("Data " + target + " tidak ditemukan!");
    }

    // (2) Sisipkan 'ob' sehingga berada di indeks 'index' (mulai dari 0)
    public void insertAt(int index, Object ob) {
        if (index <= 0 || head == null) {
            insertHead(ob);
            return;
        }
        CListNode curr = head;
        for (int i = 0; i < index - 1 && curr != tail; i++) {
            curr = curr.next;              // berhenti di node SEBELUM posisi tujuan (atau di tail)
        }
        CListNode n = new CListNode(ob);
        n.next = curr.next;
        curr.next = n;
        if (curr == tail) {
            tail = n;                      // disisipkan di ujung: tail pindah
        }
    }

    // ---------- HAPUS ----------
    public void deleteHead() {
        if (head == null) {
            System.out.println("Delete head: list is empty");
            return;
        }
        if (head == tail) {        // hanya 1 node: list jadi kosong
            head = null;
            tail = null;
        } else {
            head = head.next;      // geser head ke node kedua
            tail.next = head;      // tail harus menunjuk head yang baru
        }
    }

    public void deleteTail() {
        if (head == null) {
            System.out.println("Delete tail: list is empty");
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            CListNode curr = head;
            while (curr.next != tail) {   // cari node SEBELUM tail (single circular: tidak ada prev, jadi harus loop)
                curr = curr.next;
            }
            curr.next = head;      // node sebelum tail kini menutup lingkaran ke head
            tail = curr;           // dialah tail yang baru
        }
    }

    // Hapus node pertama yang isinya sama dengan ob (di mana pun posisinya)
    public void deleteByData(Object ob) {
        if (head == null) {
            System.out.println("Delete: list is empty");
            return;
        }
        if (head.obj.equals(ob)) {
            deleteHead();
            return;
        }
        CListNode prev = head;
        CListNode curr = head.next;
        while (curr != head && !curr.obj.equals(ob)) {  // berhenti jika kembali ke head (satu putaran penuh)
            prev = curr;                                // BUKAN "!= null": di list melingkar tidak ada null
            curr = curr.next;
        }
        if (curr == head) {
            System.out.println("Data " + ob + " tidak ditemukan!");
        } else if (curr == tail) {
            deleteTail();
        } else {
            prev.next = curr.next; // lompati node target
        }
    }

    // Hapus node pada indeks tertentu (mulai dari 0)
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
        CListNode curr = head;
        for (int i = 0; i < index - 1 && curr != tail; i++) {
            curr = curr.next;              // berhenti di node SEBELUM yang dihapus (atau di tail)
        }
        CListNode target = curr.next;
        if (target == head) {              // sudah satu putaran penuh: indeks melebihi panjang list
            System.out.println("Indeks " + index + " di luar jangkauan!");
        } else if (target == tail) {
            deleteTail();
        } else {
            curr.next = target.next;       // lompati node target
        }
    }

    // ---------- CARI & TAMPIL ----------
    public boolean find(Object ob) {
        if (head == null) {
            return false;
        }
        CListNode curr = head;
        do {                       // do-while: kerjakan dulu, baru cek (supaya head ikut diperiksa)
            if (curr.obj.equals(ob)) {
                return true;
            }
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    public void printList() {
        if (head == null) {
            System.out.println("CircularList: (kosong)");
            return;
        }
        System.out.print("CircularList: ");
        CListNode curr = head;
        do {                       // while biasa tidak cocok: kondisi "curr != head" sudah salah di awal
            System.out.print(curr.obj + " -> ");
            curr = curr.next;
        } while (curr != head);
        System.out.println("(kembali ke head: " + head.obj + ")");
    }
}