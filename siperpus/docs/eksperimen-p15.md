# Eksperimen Pertemuan 15

1. **Kata sandi salah tiga kali.** Dua kegagalan pertama menampilkan "Username atau kata sandi salah." beserta sisa percobaan. Pada kegagalan ketiga muncul "Login gagal 3 kali. Aplikasi ditutup.", lalu dialog tertutup dan aplikasi keluar karena hasil login `null`.
2. **Username `admin` diapit spasi.** Login berhasil (Administrator). Spasi dibuang oleh `username.trim()` di `AutentikasiService.login`.
3. **Tanpa `config.properties`.** Muncul "Database tidak dapat dihubungi. Pastikan MySQL aktif." dengan detail "File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties."
4. **`SHA2('admin123', 256)`.** Hasilnya sama persis dengan kolom `password_hash` milik admin (64 karakter heksadesimal).
