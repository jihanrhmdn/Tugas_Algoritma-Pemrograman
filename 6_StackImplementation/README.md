# Stack Implementation (Array)

Stack sederhana yang dibuat dari array. Kapasitas tetap 5 data.

## File

| File | Fungsi |
|---|---|
| `StackImpl.java` | Stack: `push`, `pop`, `peek`, `display` |
| `Main.java` | Program untuk mencoba |

## Cara Menjalankan

```
javac *.java
java Main
```

## Contoh Output

```
Isi stack:
30
20
10
Pop  : 30
Peek : 20
Stack penuh!
```

## Konsep Singkat

`top` menunjuk posisi data paling atas (`-1` berarti kosong). `push` menaikkan `top` lalu menyimpan data. `pop` mengambil data di `top` lalu menurunkannya. Kalau `top` sudah 4, stack penuh.