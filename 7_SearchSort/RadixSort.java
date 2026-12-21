// RADIX SORT (LSD): urutkan per DIGIT, dari satuan, puluhan, ratusan, dst.
// Tidak membandingkan antar-elemen. Tiap putaran memakai counting sort pada satu digit.
// Kompleksitas: O(d * (n + k)), d = jumlah digit angka terbesar, k = 10 (basis desimal).
// Stabil, memori tambahan O(n + k).
// KETERBATASAN: versi ini hanya untuk bilangan bulat NON-NEGATIF.
// compare  = hanya pencarian nilai maksimum (menentukan jumlah putaran).
// exchange = tiap data yang ditulis kembali ke array utama (n per putaran digit).
public class RadixSort {
    public static void sort(int[] a) {
        int n = a.length;
        if (n == 0) {
            return;
        }
        int max = a[0];
        for (int i = 1; i < n; i++) {
            Counter.compare++;
            if (a[i] > max) {
                max = a[i];
            }
        }
        // exp = 1 (satuan), 10 (puluhan), 100 (ratusan), ... selama masih ada digit pada 'max'
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(a, exp);
        }
    }

    private static void countingSortByDigit(int[] a, int exp) {
        int n = a.length;
        int[] output = new int[n];
        int[] count = new int[10];       // 10 "keranjang" untuk digit 0..9

        for (int i = 0; i < n; i++) {
            count[(a[i] / exp) % 10]++;  // hitung berapa data per digit
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];    // jumlah kumulatif = batas akhir tiap keranjang
        }
        for (int i = n - 1; i >= 0; i--) {   // dari belakang agar urutan data kembar terjaga (stabil)
            int d = (a[i] / exp) % 10;
            output[count[d] - 1] = a[i];
            count[d]--;
        }
        for (int i = 0; i < n; i++) {
            a[i] = output[i];            // salin hasil putaran ini kembali ke array utama
            Counter.exchange++;
        }
    }
}