// Penghitung bersama. static = satu nilai yang dipakai semua class (tidak perlu new Counter()).
public class Counter {
    public static long compare = 0;   // jumlah perbandingan data
    public static long exchange = 0;  // jumlah pertukaran/perpindahan data

    public static void reset() {      // dikosongkan sebelum tiap algoritma dijalankan
        compare = 0;
        exchange = 0;
    }
}