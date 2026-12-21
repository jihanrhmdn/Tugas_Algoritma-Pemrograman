// SEQUENTIAL SEARCH: periksa satu per satu dari depan sampai ketemu.
// Kelebihan: data TIDAK harus urut.
// Kompleksitas: terbaik O(1), terburuk dan rata-rata O(n).
// Dua versi: iteratif (loop) dan rekursif (memanggil dirinya sendiri).
public class SequentialSearch {

    // ---------- VERSI ITERATIF ----------
    public static int search(int[] a, int key) {
        for (int i = 0; i < a.length; i++) {
            Counter.compare++;            // hitung tiap pembandingan a[i] dengan key
            if (a[i] == key) {
                return i;                 // ketemu: kembalikan indeks
            }
        }
        return -1;                        // sampai habis, tidak ada
    }

    // ---------- VERSI REKURSIF ----------
    public static int recursive(int[] a, int key) {      // pintu masuk sederhana
        return recursive(a, key, 0);                      // mulai periksa dari indeks 0
    }

    private static int recursive(int[] a, int key, int i) {
        if (i >= a.length) {              // basis rekursi: sudah melewati elemen terakhir, tidak ketemu
            return -1;
        }
        Counter.compare++;
        if (a[i] == key) {
            return i;                     // ketemu
        }
        return recursive(a, key, i + 1);  // lanjut ke elemen berikutnya (menggantikan loop)
    }
}