# Stack dan Queue (Circular Linked List)

- **Stack**: tumpukan, terakhir masuk pertama keluar (LIFO).
- **Queue**: antrean, pertama masuk pertama keluar (FIFO).

Keduanya memakai circular linked list sebagai tempat penyimpanan.

## File

| File | Fungsi |
|---|---|
| `CListNode.java` | Satu kotak (sama dengan folder 04) |
| `CircularLinkedList.java` | List melingkar (sama dengan folder 04) |
| `Stack.java` | `push`, `pop`, `peek`, `display` |
| `Queue.java` | `enqueue`, `dequeue`, `peek`, `display` |
| `Main.java` | Program untuk mencoba |

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
=== STACK ===
TOP -> 3 -> 2 -> 1 -> BOTTOM
Pop  : 3
=== QUEUE ===
FRONT -> 1 -> 2 -> 3 -> REAR
Dequeue : 1
```

## Konsep Singkat

| | Masuk lewat | Keluar lewat |
|---|---|---|
| Stack | awal list (`insertHead`) | awal list (`deleteHead`) |
| Queue | akhir list (`insertTail`) | awal list (`deleteHead`) |

Nilai `-1` dikembalikan saat stack atau queue kosong, sebagai tanda tidak ada data.