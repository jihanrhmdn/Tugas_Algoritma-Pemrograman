// INSERTION SORT: sisipkan tiap elemen ke posisi yang benar di bagian kiri.
// Terbaik O(n) (sudah urut), terburuk O(n^2).
// Exchange = jumlah pergeseran + 1 penempatan key (jika key berpindah).
public class InsertionSort {
    public static void sort(int[] a) {
        int n = a.length;
        for (int i = 1; i < n; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0) {
                Counter.compare++;
                if (a[j] > key) {
                    a[j + 1] = a[j];      // geser ke kanan
                    Counter.exchange++;
                    j--;
                } else {
                    break;                // posisi ditemukan, berhenti
                }
            }
            a[j + 1] = key;
            if (j + 1 != i) {             // key benar-benar berpindah tempat
                Counter.exchange++;
            }
        }
    }
}