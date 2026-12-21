// ListNode = satu "kotak" di single linked list.
// datanya bertipe Object, jadi satu list bisa menyimpan apa saja: angka, string, dan lain-lain.
public class ListNode {
    Object obj;      // isi kotak
    ListNode next;   // kotak berikutnya (null jika ini kotak terakhir)

    public ListNode(Object ob) {             // constructor 1: node berdiri sendiri
        obj = ob;
        next = null;
    }

    public ListNode(Object ob, ListNode n) { // constructor 2: sekalian disambungkan ke node n
        obj = ob;
        next = n;
    }
}