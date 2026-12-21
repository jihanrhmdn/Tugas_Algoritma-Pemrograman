// DListNode = kotak untuk DOUBLE linked list.
// punya dua penunjuk: next (ke depan) dan prev (ke belakang).
public class DListNode {
    Object obj;        // isi kotak
    DListNode next;    // kotak sesudahnya (null jika ini yang terakhir)
    DListNode prev;    // kotak sebelumnya (null jika ini yang pertama)

    public DListNode(Object ob) {                  // constructor 1: berdiri sendiri
        obj = ob;
        next = null;
        prev = null;
    }

    public DListNode(Object ob, DListNode p, DListNode n) { // constructor 2: langsung disambungkan
        obj = ob;
        prev = p;
        next = n;
    }
}