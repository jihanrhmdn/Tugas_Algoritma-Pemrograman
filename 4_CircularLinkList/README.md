# Circular Linked List

Linked list melingkar. Kotak terakhir menunjuk kembali ke kotak pertama, jadi tidak ada `null` di ujung. Ada `head` dan `tail`.

## File

| File | Fungsi |
|---|---|
| `CListNode.java` | Satu kotak: `data` dan `next` |
| `CircularLinkedList.java` | List dan semua operasinya |
| `Main.java` | Program untuk mencoba |

## Operasi

- Tambah: `insertHead`, `insertTail`, `insertAfter` (di tengah)
- Hapus: `deleteHead`, `deleteTail`, `deleteByData`
- Tampil: `printList`

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
10 -> 20 -> 30 -> (kembali ke 10)
5 -> 10 -> 20 -> 30 -> (kembali ke 5)
5 -> 10 -> 20 -> 25 -> 30 -> (kembali ke 5)
```

## Konsep Singkat

Aturan yang selalu dijaga: `tail.next == head`. Setiap kali `head` atau `tail` berganti, sambungan itu harus diperbarui supaya lingkaran tidak putus. Karena tidak ada `null`, loop memakai `do-while` dan berhenti saat kembali ke `head`.