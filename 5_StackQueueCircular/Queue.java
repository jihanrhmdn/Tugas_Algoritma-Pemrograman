// queue (FIFO) berbasis circular linked list.
// masuk di belakang (tail), keluar dari depan (head).
// cocok dengan circular list karena insertTail dan deleteHead keduanya tanpa loop.
public class Queue {
    private CircularLinkedList list = new CircularLinkedList();

    public boolean isEmpty() {
        return list.isEmpty();
    }

    // ENQUEUE = masuk antrean di belakang (insertTail: lewat tail, tanpa loop)
    public void enqueue(Object ob) {
        list.insertTail(ob);
    }

    // DEQUEUE = keluar dari depan
    public Object dequeue() {
        if (list.isEmpty()) {
            System.out.println("Queue kosong!");
            return null;
        }
        Object data = list.retrieveHead(); // orang paling depan
        list.deleteHead();                 // keluarkan dari antrean
        return data;
    }

    // PEEK = lihat orang paling depan tanpa mengeluarkannya
    public Object peek() {
        if (list.isEmpty()) {
            System.out.println("Queue kosong!");
            return null;
        }
        return list.retrieveHead();
    }

    public void display() {
        if (list.isEmpty()) {
            System.out.println("FRONT -> (kosong)");
            return;
        }
        System.out.print("FRONT -> ");
        CListNode curr = list.getHead();
        do {
            System.out.print(curr.obj + " -> ");
            curr = curr.next;
        } while (curr != list.getHead());
        System.out.println("REAR");
    }
}