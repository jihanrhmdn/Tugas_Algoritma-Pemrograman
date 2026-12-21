// BINARY TREE SORT: masukkan semua data ke Binary Search Tree (BST), lalu baca dengan urutan INORDER.
// Aturan BST: data lebih kecil ke kiri, data lebih besar atau sama ke kanan.
// Inorder (kiri -> akar -> kanan) pada BST selalu menghasilkan data terurut.
// Kompleksitas: rata-rata O(n log n); terburuk O(n^2) jika data sudah urut (pohon miring seperti linked list).
// Memori tambahan O(n) untuk node pohon.
// compare  = tiap pembandingan data baru dengan node saat penyisipan.
// exchange = tiap data yang ditulis kembali ke array saat inorder (tidak ada swap di algoritma ini).
public class BinaryTreeSort {

    private static class Node {          // node pohon: punya DUA anak (left dan right)
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    private static int index;            // posisi tulis berikutnya di array saat inorder

    public static void sort(int[] a) {
        Node root = null;
        for (int i = 0; i < a.length; i++) {
            root = insert(root, a[i]);   // tahap 1: bangun pohon
        }
        index = 0;
        inorder(root, a);                // tahap 2: baca terurut dan tulis kembali ke array
    }

    private static Node insert(Node node, int value) {
        if (node == null) {              // tempat kosong ditemukan: buat node baru di sini
            return new Node(value);
        }
        Counter.compare++;
        if (value < node.data) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);   // sama atau lebih besar ke kanan (menjaga urutan data kembar)
        }
        return node;
    }

    private static void inorder(Node node, int[] a) {
        if (node == null) {
            return;
        }
        inorder(node.left, a);           // 1. seluruh subpohon kiri (yang lebih kecil)
        a[index++] = node.data;          // 2. node ini
        Counter.exchange++;
        inorder(node.right, a);          // 3. seluruh subpohon kanan (yang lebih besar)
    }
}