# SiPerpus

SiPerpus (Sistem Informasi Perpustakaan) adalah aplikasi desktop untuk mencatat data buku, anggota, peminjaman, dan laporan perpustakaan. Proyek akhir mata kuliah Pemrograman Berbasis Objek 2, UNISKA Banjarmasin.

## Fitur

- Login petugas dengan kata sandi yang disimpan sebagai hash, dibatasi 3 kali percobaan.
- Tambah, ubah, hapus, dan cari data buku serta anggota.
- Peminjaman dengan pemeriksaan stok, batas 3 buku per anggota, jatuh tempo 7 hari.
- Pengembalian dengan denda Rp1.000 per hari keterlambatan.
- Laporan peminjaman per rentang tanggal dan status, rekap per buku, ekspor CSV, dan cetak.

## Prasyarat

| Perangkat | Versi |
|---|---|
| JDK | 25 (sesuai `maven.compiler.release` pada `pom.xml`) |
| Apache NetBeans dengan Maven | terbaru |
| MySQL atau MariaDB | MySQL 8 (Laragon) |

## Instalasi

1. Clone repository ini, lalu buka foldernya di NetBeans.
2. Jalankan MySQL, lalu jalankan `database/pbo2_perpustakaan.sql`. Skrip ini menghapus dan membuat ulang database beserta data contoh.
3. Salin `config.example.properties` menjadi `config.properties`, lalu isi alamat, user, dan kata sandi MySQL.
4. Jalankan proyek (F6), lalu masuk dengan akun contoh.

| Username | Kata sandi |
|---|---|
| admin | admin123 |
| petugas | petugas123 |

Akun contoh hanya untuk latihan.

## Membuat File JAR

1. Klik kanan proyek, pilih Clean and Build.
2. File `target/siperpus.jar` berisi aplikasi, FlatLaf, dan MySQL Connector/J.
3. Letakkan `siperpus.jar` dan `config.properties` di folder yang sama, lalu jalankan dari folder tersebut:

```bash
java -jar siperpus.jar
```

## Struktur Paket

| Paket | Tanggung jawab |
|---|---|
| `model` | Data: Buku, Anggota, Peminjaman, Pengguna, data laporan |
| `dao`, `dao.jdbc`, `dao.memori` | Interface akses data, implementasi MySQL dan memori |
| `service` | Aturan peminjaman dan autentikasi |
| `controller` | Menghubungkan view dengan service atau DAO |
| `view` | Form Swing (`.java` dan `.form`) |
| `util` | Validasi, format, ekspor CSV |
| `config` | Koneksi database |

## Pengujian

Jalankan Test di NetBeans atau `mvn test`. Test tidak memerlukan database.

## Alur Kerja Git Tim

1. Buat branch untuk setiap fitur, misalnya `fitur/laporan-rekap`.
2. Commit kecil dengan pesan jelas. File `.form` di-commit bersama `.java`.
3. Push branch, buat pull request ke `main`, isi template.
4. Minimal satu anggota lain mereview sebelum merge.
5. Jangan commit `config.properties` atau folder `target`.

## Tim dan Deklarasi AI

| Nama | NPM | Kontribusi utama |
|---|---|---|
| Elvira | (isi) | (isi) |

Claude (Anthropic) membantu menyusun kode Pertemuan 14 dan 15, file `.form`, pengujian di MariaDB, dan draf dokumentasi. Cara tim memeriksa hasilnya: (isi).
