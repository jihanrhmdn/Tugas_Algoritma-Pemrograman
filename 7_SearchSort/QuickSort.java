// QUICK SORT: pilih pivot, kecil ke kiri, besar ke kanan, ulangi rekursif.
// Rata-rata O(n log n), terburuk O(n^2) (mis. data sudah urut dengan pivot elemen terakhir).
public class QuickSort {
    public static void sort(int[] a) {
        quickSort(a, 0, a.length - 1);
    }

    private static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            quickSort(a, low, p - 1);
            quickSort(a, p + 1, high);
        }
    }

    private static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            Counter.compare++;
            if (a[j] <= pivot) {
                i++;
                if (i != j) {             // tukar hanya jika posisinya berbeda
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                    Counter.exchange++;
                }
            }
        }
        if (i + 1 != high) {              // taruh pivot di posisi finalnya
            int temp = a[i + 1];
            a[i + 1] = a[high];
            a[high] = temp;
            Counter.exchange++;
        }
        return i + 1;
    }
}