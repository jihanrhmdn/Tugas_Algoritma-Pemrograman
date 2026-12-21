public class Main {
    public static void main(String[] args) {

        // stack (LIFO)
        System.out.println("=== STACK (LIFO) ===");
        Stack stack = new Stack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.display();                                  // TOP -> 3 -> 2 -> 1 -> BOTTOM
        System.out.println("Peek : " + stack.peek());     // 3
        System.out.println("Pop  : " + stack.pop());      // 3 (terakhir masuk, keluar pertama)
        System.out.println("Pop  : " + stack.pop());      // 2
        stack.display();                                  // TOP -> 1 -> BOTTOM
        System.out.println("Pop  : " + stack.pop());      // 1
        System.out.println("Pop  : " + stack.pop());      // stack kosong
        stack.display();                                  // TOP -> (kosong)

        // queue (FIFO)
        System.out.println("\n=== QUEUE (FIFO) ===");
        Queue queue = new Queue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.display();                                  // FRONT -> 1 -> 2 -> 3 -> REAR
        System.out.println("Peek    : " + queue.peek());    // 1
        System.out.println("Dequeue : " + queue.dequeue()); // 1 (masuk pertama, keluar pertama)
        System.out.println("Dequeue : " + queue.dequeue()); // 2
        queue.display();                                  // FRONT -> 3 -> REAR
        queue.enqueue(4);                                 // antrean dipakai ulang setelah ada yang keluar
        queue.display();                                  // FRONT -> 3 -> 4 -> REAR
        System.out.println("Dequeue : " + queue.dequeue()); // 3
        System.out.println("Dequeue : " + queue.dequeue()); // 4
        System.out.println("Dequeue : " + queue.dequeue()); // antrean kosong
        queue.display();                                  // FRONT -> (kosong)
    }
}