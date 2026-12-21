# Double Linked List

Linked list dua arah. Setiap kotak punya `next` (ke depan) dan `prev` (ke belakang), sehingga bisa dibaca maju dan mundur. Ada `head` dan `tail`.

## File

| File | Fungsi |
|---|---|
| `DListNode.java` | Satu kotak: `data`, `next`, `prev` |
| `DLinkedList.java` | List dan semua operasinya |
| `Main.java` | Program untuk mencoba |

## Operasi

- Tambah: `insertHead`, `insertTail`, `insertAfter` (di tengah)
- Hapus: `deleteHead`, `deleteTail`, `deleteByData`
- Tampil: `printForward`, `printBackward`

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
Maju   : 10 <-> 20 <-> 30 <-> null
Mundur : 30 <-> 20 <-> 10 <-> null
Maju   : 5 <-> 10 <-> 20 <-> 30 <-> null
Maju   : 5 <-> 10 <-> 20 <-> 25 <-> 30 <-> null
```

## Konsep Singkat

Setiap sambungan `next` harus punya pasangan `prev`. Karena ada `tail` dan `prev`, menambah dan menghapus di ujung belakang tidak perlu berjalan dari awal. Menyisipkan di tengah mengubah empat sambungan.