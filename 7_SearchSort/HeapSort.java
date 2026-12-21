// HEAP SORT: ubah array menjadi MAX-HEAP (induk selalu >= anak), lalu ambil akar (terbesar)
// berulang kali dan taruh di ujung kanan.
// Heap disimpan di array biasa. Untuk node di indeks i:
//   anak kiri = 2*i + 1, anak kanan = 2*i + 2.
// Kompleksitas: SELALU O(n log n), memori tambahan O(1), tidak stabil.
public class HeapSort {
    public static void sort(int[] a) {
        int n = a.length;

        // Tahap 1: bangun max-heap, mulai dari induk terakhir (n/2 - 1) mundur sampai akar
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(a, n, i);
        }

        // Tahap 2: tukar akar (terbesar) ke posisi akhir, kecilkan heap, perbaiki akar
        for (int end = n - 1; end > 0; end--) {
            int temp = a[0];
            a[0] = a[end];
            a[end] = temp;
            Counter.exchange++;
            heapify(a, end, 0);          // heap sekarang hanya berisi 'end' elemen
        }
    }

    // Tenggelamkan node i sampai sifat max-heap terpenuhi
    private static void heapify(int[] a, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n) {
            Counter.compare++;
            if (a[left] > a[largest]) {
                largest = left;
            }
        }
        if (right < n) {
            Counter.compare++;
            if (a[right] > a[largest]) {
                largest = right;
            }
        }
        if (largest != i) {              // ada anak yang lebih besar dari induk: tukar, lanjut turun
            int temp = a[i];
            a[i] = a[largest];
            a[largest] = temp;
            Counter.exchange++;
            heapify(a, n, largest);
        }
    }
}