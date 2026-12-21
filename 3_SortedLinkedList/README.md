# Sorted Linked List

Linked list yang isinya selalu urut dari kecil ke besar. Posisi data ditentukan otomatis oleh nilainya.

## File

| File | Fungsi |
|---|---|
| `ListNode.java` | Satu kotak: `data` dan `next` |
| `SortedLinkedList.java` | List urut: `insert`, `delete`, `display` |
| `Main.java` | Program untuk mencoba |

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
5 -> 10 -> 20 -> 25 -> 30 -> kosong
10 -> 20 -> 25 -> 30 -> kosong
10 -> 20 -> 30 -> kosong
Data 99 tidak ditemukan!
```

## Konsep Singkat

Saat `insert`, program berjalan dari depan dan berhenti begitu ketemu angka yang lebih besar, lalu angka baru ditaruh tepat sebelumnya. Dua penunjuk dipakai: `sekarang` (kotak yang sedang dilihat) dan `sebelum` (kotak tepat di belakangnya).