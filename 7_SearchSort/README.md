# Searching dan Sorting

Algoritma pencarian dan pengurutan, lengkap dengan penghitung **compare** (jumlah perbandingan data) dan **exchange** (jumlah tukar atau pindah data).

## File

| File | Fungsi |
|---|---|
| `Counter.java` | Penghitung compare dan exchange |
| `SequentialSearch.java` | Pencarian berurutan (iteratif dan rekursif) |
| `BinarySearch.java` | Pencarian biner (iteratif dan rekursif) |
| `BubbleSort.java`, `SelectionSort.java`, `InsertionSort.java` | Sorting sederhana |
| `ShellSort.java`, `QuickSort.java`, `MergeSort.java` | Sorting lanjutan |
| `BinaryTreeSort.java`, `HeapSort.java`, `RadixSort.java` | Sorting berbasis pohon, heap, dan digit |
| `Main.java` | Menjalankan semuanya pada tiga kondisi data |

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output (data acak)

```
Bubble    : [5, 11, 12, 22, 25, 64, 90] compare= 21 exchange= 15
Selection : [5, 11, 12, 22, 25, 64, 90] compare= 21 exchange=  3
Insertion : [5, 11, 12, 22, 25, 64, 90] compare= 17 exchange= 20
Quick     : [5, 11, 12, 22, 25, 64, 90] compare= 17 exchange=  3
Merge     : [5, 11, 12, 22, 25, 64, 90] compare= 12 exchange= 20
```

## Kompleksitas

| Algoritma | Terbaik | Rata-rata | Terburuk |
|---|---|---|---|
| Sequential search | O(1) | O(n) | O(n) |
| Binary search (data harus urut) | O(1) | O(log n) | O(log n) |
| Bubble, Insertion | O(n) | O(n²) | O(n²) |
| Selection | O(n²) | O(n²) | O(n²) |
| Quick | O(n log n) | O(n log n) | O(n²) |
| Merge, Heap | O(n log n) | O(n log n) | O(n log n) |
| Radix | O(d·(n+k)) | O(d·(n+k)) | O(d·(n+k)) |

## Aturan Hitung

- **compare**: tiap dua data dibandingkan.
- **exchange**: tiap tukar posisi dihitung 1. Pada Insertion, Shell, dan Merge, tiap data yang dipindah atau ditulis ke array dihitung 1.