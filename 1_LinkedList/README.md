# Single Linked List

Linked list satu arah. Setiap kotak (node) menyimpan data dan penunjuk ke kotak berikutnya. Data bertipe `Object`, jadi bisa berisi angka maupun teks. Hanya ada `head`.

## File

| File | Fungsi |
|---|---|
| `ListNode.java` | Satu kotak: `obj` dan `next` |
| `LinkedList.java` | List dan semua operasinya |
| `Main.java` | Program untuk mencoba |

## Operasi

- Tambah: `insertHead`, `insertTail`, `insertAfter`, `insertAt`
- Hapus: `deleteHead`, `deleteTail`, `deleteByData`, `deleteAt`
- Lain-lain: `find`, `retrieveHead`, `isEmpty`, `printList`

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
LinkedList: 10 -> 20 -> 30 -> null
LinkedList: 5 -> 10 -> 20 -> 30 -> null
Head    : 5
Ada 20? : true
```

## Konsep Singkat

`head` menunjuk kotak pertama. Untuk sampai ke kotak terakhir, program harus berjalan dari `head` sampai `next`-nya `null`. Menambah di depan cepat, menambah di belakang harus berjalan dulu.