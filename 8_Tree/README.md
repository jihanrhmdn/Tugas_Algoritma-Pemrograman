# Binary Search Tree

Pohon biner yang menyimpan NIM dan nama mahasiswa. Aturan: NIM lebih kecil ke kiri, lebih besar ke kanan.

## File

| File | Fungsi |
|---|---|
| `Node.java` | Satu kotak: `NIM`, `Nama`, `left`, `right` |
| `BinarySearchTree.java` | Pohon dan semua operasinya |
| `Main.java` | Program untuk mencoba |

## Operasi

- `insert`, `search`, `delete`
- `inorder`, `preorder`, `postorder`

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
== INORDER ==
NIM = 230101 , Nama = Ahmad Fauzi
NIM = 230102 , Nama = Budi Santoso
NIM = 230103 , Nama = Citra Lestari
NIM = 230105 , Nama = Eka Putri
NIM = 230108 , Nama = Hadi Pratama
```

## Konsep Singkat

- **Inorder** (kiri, tengah, kanan): hasilnya terurut.
- **Preorder** (tengah, kiri, kanan) dan **postorder** (kiri, kanan, tengah).
- **Delete** punya tiga kasus: tanpa anak (dibuang), satu anak (anaknya naik), dua anak (diganti angka terkecil di sisi kanan).
- Kecepatan: rata-rata O(log n), terburuk O(n) kalau data dimasukkan sudah urut.