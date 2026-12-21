// SHELL SORT: insertion sort dengan loncatan 'gap' yang mengecil sampai 1.
// Kompleksitas tergantung urutan gap; dengan gap n/2 terburuk O(n^2), praktisnya jauh lebih cepat.
public class ShellSort {
    public static void sort(int[] a) {
        int n = a.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = a[i];
                int j = i;
                while (j >= gap) {
                    Counter.compare++;
                    if (a[j - gap] > temp) {
                        a[j] = a[j - gap];
                        Counter.exchange++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                a[j] = temp;
                if (j != i) {
                    Counter.exchange++;
                }
            }
        }
    }
}