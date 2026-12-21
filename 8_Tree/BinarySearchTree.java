public class BinarySearchTree {
    Node root;

    void insert(int nim, String nama) {
        root = tambah(root, nim, nama);
    }

    Node tambah(Node node, int nim, String nama) {
        if (node == null) return new Node(nim, nama);
        if (nim < node.NIM) node.left = tambah(node.left, nim, nama);
        else node.right = tambah(node.right, nim, nama);
        return node;
    }

    Node search(int nim) {
        Node node = root;
        while (node != null && node.NIM != nim) {
            if (nim < node.NIM) node = node.left;
            else node = node.right;
        }
        return node;
    }

    void delete(int nim) {
        root = hapus(root, nim);
    }

    Node hapus(Node node, int nim) {
        if (node == null) return null;
        if (nim < node.NIM) node.left = hapus(node.left, nim);
        else if (nim > node.NIM) node.right = hapus(node.right, nim);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node kecil = node.right;            // cari yang paling kiri di sisi kanan
            while (kecil.left != null) kecil = kecil.left;
            kecil.left = node.left;             // titipkan anak kiri di situ
            return node.right;                  // anak kanan naik
        }
        return node;
    }

    void inorder(Node node) {      // kiri, tengah, kanan
        if (node == null) return;
        inorder(node.left);
        System.out.println(node.NIM + " " + node.Nama);
        inorder(node.right);
    }

    void preorder(Node node) {     // tengah, kiri, kanan
        if (node == null) return;
        System.out.println(node.NIM + " " + node.Nama);
        preorder(node.left);
        preorder(node.right);
    }

    void postorder(Node node) {    // kiri, kanan, tengah
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.NIM + " " + node.Nama);
    }
}