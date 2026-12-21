// BINARY SEARCH: SYARAT data sudah URUT.
// Periksa elemen tengah. Jika key lebih kecil, buang separuh kanan; jika lebih besar, buang separuh kiri.
// Tiap langkah membuang separuh data, jadi kompleksitas O(log n) (terbaik O(1)).
// Dua versi: iteratif (loop) dan rekursif (memanggil dirinya sendiri).
public class BinarySearch {

    // ---------- VERSI ITERATIF ----------
    public static int iterative(int[] a, int key) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {             // selama masih ada ruang pencarian
            int mid = (low + high) / 2;   // elemen tengah
            Counter.compare++;            // pembandingan 1: a[mid] == key ?
            if (a[mid] == key) {
                return mid;
            }
            Counter.compare++;            // pembandingan 2: a[mid] < key ?
            if (a[mid] < key) {
                low = mid + 1;            // key ada di kanan
            } else {
                high = mid - 1;           // key ada di kiri
            }
        }
        return -1;
    }

    // ---------- VERSI REKURSIF ----------
    public static int recursive(int[] a, int key) {      // pintu masuk sederhana
        return recursive(a, key, 0, a.length - 1);
    }

    private static int recursive(int[] a, int key, int low, int high) {
        if (low > high) {                 // basis rekursi: ruang pencarian habis
            return -1;
        }
        int mid = (low + high) / 2;
        Counter.compare++;
        if (a[mid] == key) {
            return mid;
        }
        Counter.compare++;
        if (a[mid] < key) {
            return recursive(a, key, mid + 1, high);   // cari di kanan
        }
        return recursive(a, key, low, mid - 1);        // cari di kiri
    }
}