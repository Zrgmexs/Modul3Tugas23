package org.example;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Kelas {@code Buku} merepresentasikan sebuah buku yang ada di perpustakaan.
 * Setiap buku memiliki judul, penulis, dan status ketersediaan.
 *
 * <p>Class ini digunakan untuk menyimpan data dasar buku yang nantinya
 * bisa dipinjam oleh pengguna melalui sistem perpustakaan.</p>
 *
 * @author Alvin
 * @version 1.0
 */
class Buku {
    private String judul;
    private String penulis;
    private boolean tersedia;

    /**
     * Konstruktor untuk membuat objek {@code Buku} baru.
     *
     * @param judul   judul buku
     * @param penulis nama penulis buku
     */
    public Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.tersedia = true;
    }

    /**
     * Mengembalikan judul buku.
     *
     * @return judul buku
     */
    public String getJudul() {
        return judul;
    }

    /**
     * Mengembalikan nama penulis buku.
     *
     * @return nama penulis
     */
    public String getPenulis() {
        return penulis;
    }

    /**
     * Mengecek apakah buku sedang tersedia untuk dipinjam.
     *
     * @return {@code true} jika tersedia, {@code false} jika sedang dipinjam
     */
    public boolean isTersedia() {
        return tersedia;
    }

    /**
     * Mengatur status ketersediaan buku.
     *
     * @param tersedia {@code true} jika buku tersedia, {@code false} jika dipinjam
     */
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    /**
     * Mengembalikan representasi string dari data buku.
     *
     * @return String berisi informasi judul, penulis, dan status buku
     */
    @Override
    public String toString() {
        return judul + " - " + penulis + (tersedia ? " (Tersedia)" : " (Dipinjam)");
    }
}

/**
 * Kelas {@code Peminjaman} digunakan untuk mencatat data peminjam dan buku yang dipinjam.
 *
 * <p>Class ini menghubungkan nama peminjam dengan objek {@link Buku}
 * yang sedang dipinjam.</p>
 */
class Peminjaman {
    private String namaPeminjam;
    private Buku buku;

    /**
     * Konstruktor untuk membuat objek {@code Peminjaman}.
     *
     * @param namaPeminjam nama peminjam buku
     * @param buku         objek buku yang dipinjam
     */
    public Peminjaman(String namaPeminjam, Buku buku) {
        this.namaPeminjam = namaPeminjam;
        this.buku = buku;
    }

    /**
     * Mengembalikan informasi lengkap tentang peminjaman.
     *
     * @return String berisi nama peminjam dan detail buku yang dipinjam
     */
    @Override
    public String toString() {
        return "Nama Peminjam: " + namaPeminjam + " | Buku: " + buku.getJudul() + " oleh " + buku.getPenulis();
    }
}

/**
 * Kelas utama {@code Perpustakaan} berfungsi sebagai sistem utama
 * untuk mengelola peminjaman dan pengembalian buku.
 *
 * <p>Program ini berjalan menggunakan menu interaktif berbasis teks
 * yang memungkinkan pengguna melihat daftar buku, meminjam, mengembalikan,
 * dan melihat daftar peminjaman.</p>
 *
 * <p><b>Fitur Utama:</b></p>
 * <ul>
 *     <li>Melihat daftar buku</li>
 *     <li>Meminjam buku</li>
 *     <li>Melihat daftar peminjaman</li>
 *     <li>Mengembalikan buku</li>
 * </ul>
 *
 * @version 1.0
 * @since 2025
 */
public class Perpustakaan {

    /**
     * Metode utama yang menjalankan program perpustakaan.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Buku> daftarBuku = new ArrayList<>();
        ArrayList<Peminjaman> daftarPeminjaman = new ArrayList<>();

        // Tambah data buku awal
        daftarBuku.add(new Buku("Laskar Pelangi", "Andrea Hirata"));
        daftarBuku.add(new Buku("Bumi Manusia", "Pramoedya Ananta Toer"));
        daftarBuku.add(new Buku("Negeri 5 Menara", "Ahmad Fuadi"));
        daftarBuku.add(new Buku("Dilan 1990", "Pidi Baiq"));

        int pilihan;
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN BUKU PERPUSTAKAAN ===");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Lihat Daftar Peminjaman");
            System.out.println("4. Kembalikan Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- DAFTAR BUKU ---");
                    for (int i = 0; i < daftarBuku.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarBuku.get(i));
                    }
                    break;

                case 2:
                    System.out.println("\n--- PEMINJAMAN BUKU ---");
                    System.out.print("Masukkan nama peminjam: ");
                    String nama = input.nextLine();

                    System.out.println("Pilih buku yang ingin dipinjam:");
                    for (int i = 0; i < daftarBuku.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarBuku.get(i));
                    }

                    System.out.print("Nomor buku: ");
                    int nomorBuku = input.nextInt();
                    input.nextLine();

                    if (nomorBuku < 1 || nomorBuku > daftarBuku.size()) {
                        System.out.println("Nomor buku tidak valid!");
                    } else {
                        Buku bukuDipinjam = daftarBuku.get(nomorBuku - 1);
                        if (bukuDipinjam.isTersedia()) {
                            bukuDipinjam.setTersedia(false);
                            daftarPeminjaman.add(new Peminjaman(nama, bukuDipinjam));
                            System.out.println("Buku berhasil dipinjam!");
                        } else {
                            System.out.println("Maaf, buku sedang dipinjam orang lain.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- DAFTAR PEMINJAMAN ---");
                    if (daftarPeminjaman.isEmpty()) {
                        System.out.println("Belum ada peminjaman.");
                    } else {
                        for (Peminjaman p : daftarPeminjaman) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- PENGEMBALIAN BUKU ---");
                    System.out.print("Masukkan judul buku yang dikembalikan: ");
                    String judulKembali = input.nextLine();

                    boolean ditemukan = false;
                    for (Buku b : daftarBuku) {
                        if (b.getJudul().equalsIgnoreCase(judulKembali) && !b.isTersedia()) {
                            b.setTersedia(true);
                            ditemukan = true;
                            System.out.println("Buku berhasil dikembalikan!");
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Buku tidak ditemukan atau belum dipinjam.");
                    }
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan sistem perpustakaan!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);

        input.close();
    }
}
