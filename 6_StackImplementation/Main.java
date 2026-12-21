public class Main {
    public static void main(String[] args) {
        StackImpl s = new StackImpl();

        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Isi stack:");
        s.display();

        System.out.println("Pop  : " + s.pop());
        System.out.println("Peek : " + s.peek());

        s.push(40);
        s.push(50);
        s.push(60);
        s.push(70);              // sudah penuh
    }
}