public class StackImpl {
    int[] isi = new int[5];     // tempat menyimpan data (maksimal 5)
    int top = -1;               // posisi data paling atas. -1 artinya stack kosong

    void push(int data) {       // memasukkan data
        if (top == 4) {
            System.out.println("Stack penuh!");
        } else {
            top = top + 1;      // naik satu posisi
            isi[top] = data;    // simpan di posisi itu
        }
    }

    int pop() {                 // mengambil data paling atas
        if (top == -1) {
            System.out.println("Stack kosong!");
            return -1;
        } else {
            int data = isi[top];
            top = top - 1;      // turun satu posisi
            return data;
        }
    }

    int peek() {                // melihat data paling atas tanpa mengambil
        if (top == -1) {
            System.out.println("Stack kosong!");
            return -1;
        } else {
            return isi[top];
        }
    }

    void display() {            // menampilkan isi dari atas ke bawah
        for (int i = top; i >= 0; i--) {
            System.out.println(isi[i]);
        }
    }
}