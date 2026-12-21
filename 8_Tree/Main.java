public class Main {
    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        tree.insert(230105, "Eka Putri");
        tree.insert(230102, "Budi Santoso");
        tree.insert(230108, "Hadi Pratama");
        tree.insert(230101, "Ahmad Fauzi");
        tree.insert(230103, "Citra Lestari");

        System.out.println("== INORDER ==");
        tree.inorder();
        System.out.println("== PREORDER ==");
        tree.preorder();
        System.out.println("== POSTORDER ==");
        tree.postorder();

        System.out.println("== SEARCH 230103 ==");
        Node n = tree.search(230103);
        System.out.println(n != null ? n.Nama : "tidak ada");

        System.out.println("== DELETE 230105 (akar) ==");
        tree.delete(230105);
        tree.preorder();
    }
}