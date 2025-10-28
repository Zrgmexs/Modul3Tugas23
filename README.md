# 📚 Sistem Peminjaman Buku Perpustakaan

Program ini merupakan simulasi sederhana dari sistem peminjaman buku di perpustakaan berbasis **Java (OOP)**.  
Pengguna dapat melihat daftar buku, meminjam buku, melihat daftar peminjaman, serta mengembalikan buku yang telah dipinjam.

---

## 🧩 Struktur Kelas

### 1. `Buku`
Kelas ini merepresentasikan data buku yang ada di perpustakaan.

**Atribut:**
- `judul` → Nama buku.
- `penulis` → Nama penulis buku.
- `tersedia` → Menandakan apakah buku sedang tersedia atau sedang dipinjam.

**Method utama:**
- `isTersedia()` → Mengecek ketersediaan buku.
- `setTersedia(boolean tersedia)` → Mengubah status buku.
- `toString()` → Menampilkan detail buku.

---

### 2. `Peminjaman`
Kelas ini digunakan untuk mencatat data peminjam dan buku yang dipinjam.

**Atribut:**
- `namaPeminjam` → Nama orang yang meminjam buku.
- `buku` → Objek buku yang dipinjam.

**Method utama:**
- `toString()` → Menampilkan detail peminjaman (nama peminjam dan buku yang dipinjam).

---

### 3. `Perpustakaan`
Kelas utama yang menjalankan program dan menampilkan menu interaktif ke pengguna.

**Menu yang tersedia:**
1. **Lihat Daftar Buku**  
   Menampilkan semua buku yang tersedia dan yang sedang dipinjam.

2. **Pinjam Buku**  
   Memungkinkan pengguna memilih buku dan memasukkan nama peminjam.  
   Jika buku tersedia, maka status buku akan berubah menjadi *Dipinjam*.

3. **Lihat Daftar Peminjaman**  
   Menampilkan daftar seluruh peminjaman aktif.

4. **Kembalikan Buku**  
   Pengguna dapat mengembalikan buku berdasarkan judulnya.  
   Status buku akan diubah kembali menjadi *Tersedia*.

5. **Keluar**  
   Mengakhiri program.

---

## 🖥️ Cara Menjalankan Program

1. Buka terminal atau IDE (misalnya IntelliJ IDEA atau VS Code).
2. Pastikan Anda memiliki **Java JDK** terpasang di komputer.
3. Simpan file dengan nama `Perpustakaan.java` di dalam folder `org/example`.
4. Jalankan perintah berikut:

   ```bash
   javac org/example/Perpustakaan.java
   java org.example.Perpustakaan
