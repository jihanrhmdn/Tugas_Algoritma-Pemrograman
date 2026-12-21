// STACK (LIFO) berbasis CIRCULAR LINKED LIST.
// Stack tidak membuat node sendiri; ia MEMAKAI CircularLinkedList (komposisi: "has-a").
// Semua aksi di satu sisi saja (head = TOP), jadi cukup insertHead dan deleteHead.
public class Stack {
    private CircularLinkedList list = new CircularLinkedList(); // private: orang luar hanya boleh
                                                                // lewat push/pop/peek, tidak bisa mengacak isinya
    public boolean isEmpty() {
        return list.isEmpty();
    }

    // PUSH = taruh di puncak (insertHead: tanpa loop, cepat)
    public void push(Object ob) {
        list.insertHead(ob);
    }

    // POP = ambil sekaligus hapus data di puncak
    public Object pop() {
        if (list.isEmpty()) {
            System.out.println("Stack kosong!");
            return null;                  // null = penanda gagal (lebih aman dari -1 karena datanya Object)
        }
        Object data = list.retrieveHead(); // simpan dulu nilainya
        list.deleteHead();                 // baru hapus node puncak (tanpa loop, cepat)
        return data;
    }

    // PEEK = lihat puncak tanpa menghapus
    public Object peek() {
        if (list.isEmpty()) {
            System.out.println("Stack kosong!");
            return null;
        }
        return list.retrieveHead();
    }

    public void display() {
        if (list.isEmpty()) {
            System.out.println("TOP -> (kosong)");
            return;
        }
        System.out.print("TOP -> ");
        CListNode curr = list.getHead();
        do {                               // do-while karena list melingkar (tidak ada null)
            System.out.print(curr.obj + " -> ");
            curr = curr.next;
        } while (curr != list.getHead());  // berhenti saat kembali ke head
        System.out.println("BOTTOM");
    }
}