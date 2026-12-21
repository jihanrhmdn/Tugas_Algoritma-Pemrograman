// BUBBLE SORT: tukar pasangan bersebelahan yang salah urutan.
// Terbaik O(n) (sudah urut, berkat flag swapped), terburuk O(n^2).
public class BubbleSort {
    public static void sort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                Counter.compare++;
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    Counter.exchange++;   // satu swap
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}