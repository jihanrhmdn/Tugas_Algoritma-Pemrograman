// CListNode = kotak untuk circular linked list.
// bentuknya sama dengan ListNode (single): obj dan next.
// bedanya ada di cara menyambungnya: node terakhir menunjuk kembali ke node pertama.
public class CListNode {
    Object obj;       // isi kotak
    CListNode next;   // kotak berikutnya

    public CListNode(Object ob) {
        obj = ob;
        next = null;  // akan diatur oleh list: node terakhir menunjuk ke head
    }
}