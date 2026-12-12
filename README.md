# Jasa Rental Sepeda - JavaFX MVC

Aplikasi desktop untuk mengelola data rental sepeda. Dibangun dengan Java 21, Maven, dan JavaFX 21.

## Menjalankan aplikasi

Persyaratan:
- JDK 21
- Apache Maven 3.9 atau lebih baru
- Koneksi internet saat pertama kali menjalankan Maven agar dependency JavaFX diunduh

Buka terminal pada folder project (folder yang berisi `pom.xml`), lalu jalankan:

```bash
mvn clean javafx:run
```

Di Windows PowerShell/CMD perintahnya sama. Pastikan `java -version` menunjukkan Java 21 dan `mvn -version` dapat dijalankan.

## Fitur dan materi yang diterapkan

1. Exception Handling: `try-catch-finally` untuk validasi input, proses file, dan penanganan kesalahan.
2. Relasi antar-objek: setiap `Rental` memiliki objek `Pelanggan` (has-a relationship).
3. Collection Framework: `ArrayList` menyimpan daftar rental dan `HashMap` mengindeks rental berdasarkan ID.
4. File I/O: data disimpan pada folder `data`.
5. Stream API: pencarian, perhitungan pendapatan, dan ekspor CSV menggunakan Stream.
6. Object Serialization/Deserialization: data otomatis disimpan/dimuat dari `data/rental.ser`.
7. JavaFX: `Stage`, `Scene`, `VBox`, `HBox`, `GridPane`, `TableView`, `TextField`, `ComboBox`, `Button`, `Label`, dan `Alert`.
8. GUI interaktif dan Event Handling: tambah, hapus, cari, refresh, dan export CSV.
9. Form Input & Validasi: kolom wajib, angka, harga/durasi positif, pilihan satuan, dan ID unik.
10. MVC: `model`, `view`, dan `controller` dipisahkan.

## File data

- `data/rental.ser`: penyimpanan objek otomatis.
- `data/rental.csv`: hasil ekspor CSV melalui tombol Export CSV.

File data dibuat otomatis ketika aplikasi menyimpan atau mengekspor data.
