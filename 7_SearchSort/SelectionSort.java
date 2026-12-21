// SELECTION SORT: cari terkecil, tukar ke depan.
// Compare SELALU O(n^2), tetapi exchange paling sedikit (maksimal n-1).
public class SelectionSort {
    public static void sort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                Counter.compare++;
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {          // tukar hanya jika memang perlu
                int temp = a[i];
                a[i] = a[minIndex];
                a[minIndex] = temp;
                Counter.exchange++;
            }
        }
    }
}