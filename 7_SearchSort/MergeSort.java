// MERGE SORT: bagi dua, urutkan, gabung.
// SELALU O(n log n). Butuh memori tambahan O(n).
// Exchange = tiap penulisan ke array utama saat penggabungan (penyalinan ke L dan R tidak dihitung).
public class MergeSort {
    public static void sort(int[] a) {
        mergeSort(a, 0, a.length - 1);
    }

    private static void mergeSort(int[] a, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(a, left, mid);
            mergeSort(a, mid + 1, right);
            merge(a, left, mid, right);
        }
    }

    private static void merge(int[] a, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) {
            L[i] = a[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = a[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            Counter.compare++;
            if (L[i] <= R[j]) {
                a[k++] = L[i++];
            } else {
                a[k++] = R[j++];
            }
            Counter.exchange++;           // satu penulisan ke array utama
        }
        while (i < n1) {
            a[k++] = L[i++];
            Counter.exchange++;
        }
        while (j < n2) {
            a[k++] = R[j++];
            Counter.exchange++;
        }
    }
}