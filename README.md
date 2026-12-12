🚴 Jasa Rental Sepeda - JavaFX MVC

Aplikasi desktop Manajemen Rental Sepeda yang dikembangkan menggunakan Java, JavaFX, Maven, dan konsep Object-Oriented Programming (OOP). Aplikasi ini dibuat untuk mengelola data penyewaan sepeda, mulai dari pencatatan pelanggan, pengelolaan transaksi rental, pencarian data, hingga penyimpanan dan ekspor data.

Project ini menerapkan berbagai konsep Pemrograman Berorientasi Objek (PBO), pengelolaan data menggunakan Collection Framework, File I/O, serta pengembangan aplikasi desktop dengan arsitektur Model-View-Controller (MVC).

📌 Fitur Aplikasi

Menambahkan data rental sepeda.

Menyimpan informasi pelanggan dan nomor telepon.

Mengelola jenis sepeda dan jenis rem.

Menghitung total biaya penyewaan secara otomatis.

Menampilkan seluruh data rental dalam tabel.

Mencari data berdasarkan ID rental, nama pelanggan, atau jenis sepeda.

Menghapus data rental yang dipilih.

Menampilkan jumlah rental dan total pendapatan.

Menyimpan data secara otomatis menggunakan Object Serialization.

Memuat kembali data ketika aplikasi dijalankan.

Mengekspor data rental ke dalam format CSV.

📚 Materi Pemrograman Berorientasi Objek (PBO)

Project ini menerapkan konsep-konsep PBO berikut:

1. Class, Object, Field, Method, Constructor, dan Object Instantiation

Class: Membuat class seperti Rental, Pelanggan, JasaRentalSepeda, dan RentalRepository.

Object: Membuat objek berdasarkan class yang telah didefinisikan.

Field: Menyimpan atribut seperti ID rental, nama pelanggan, jenis sepeda, harga sewa, dan durasi.

Method: Menggunakan method seperti hitungTotal(), tambah(), hapus(), dan cariNama().

Constructor: Menginisialisasi objek dan nilai atribut.

Object Instantiation: Membuat objek menggunakan keyword new.

2. Encapsulation dan Access Modifier

Menerapkan enkapsulasi dengan menggunakan field private agar data tidak dapat diakses secara langsung dari luar class.

Menggunakan access modifier seperti private, public, dan protected untuk mengatur hak akses terhadap atribut, constructor, dan method.

3. Inheritance, Extends, dan Super

Menerapkan pewarisan menggunakan class Rental sebagai parent class dan JasaRentalSepeda sebagai child class.

Menggunakan:

extends untuk mewarisi class.

super() untuk memanggil constructor dari parent class.

4. Polymorphism dan Abstraction

Abstract Class: Class Rental digunakan sebagai kerangka dasar untuk jenis rental.

Abstract Method: Method getJenisRem() didefinisikan sebagai method abstrak.

Method Overriding: Class JasaRentalSepeda mengimplementasikan kembali method getJenisRem().

Polymorphism: Objek JasaRentalSepeda dapat diperlakukan menggunakan referensi bertipe Rental.

5. Exception Handling

Menggunakan mekanisme penanganan kesalahan dengan:

try untuk menjalankan proses yang berpotensi menghasilkan kesalahan.

catch untuk menangani exception.

finally untuk menjalankan proses yang tetap diperlukan setelah penanganan exception.

Diterapkan pada validasi input, penyimpanan data, pembacaan file, dan ekspor CSV.

6. Relasi Antar-Objek

Menerapkan hubungan antar-objek (has-a relationship), yaitu objek Rental memiliki objek Pelanggan untuk menyimpan informasi pelanggan yang melakukan penyewaan.

7. Collection Framework

Menggunakan:

ArrayList untuk menyimpan dan mengelola daftar objek rental.

HashMap untuk mengelompokkan dan mencari data rental berdasarkan ID.

8. File I/O

Menggunakan operasi input dan output file untuk menyimpan serta membaca data aplikasi.

Implementasi terdapat pada class FileService.

9. Stream API

Menggunakan Stream API untuk:

Melakukan pencarian data dengan filter().

Mengolah data dengan map().

Menghitung total pendapatan menggunakan mapToLong() dan sum().

Mengumpulkan hasil pengolahan menggunakan collect().

10. Object Serialization dan Deserialization

Menggunakan:

ObjectOutputStream untuk menyimpan objek rental ke file.

ObjectInputStream untuk membaca kembali objek yang telah disimpan.

Penyimpanan dilakukan pada file data/rental.ser.

🖥️ JavaFX dan GUI Interaktif

Aplikasi menggunakan JavaFX untuk membangun antarmuka desktop.

Materi JavaFX yang diterapkan:

1. Stage dan Scene

Menggunakan Stage sebagai jendela utama aplikasi dan Scene sebagai tempat menampilkan antarmuka.

2. Layout

Menggunakan beberapa layout JavaFX:

VBox

HBox

GridPane

3. Controls

Menggunakan komponen antarmuka:

TextField

ComboBox

Button

Label

TableView

TableColumn

Alert

4. GUI Interaktif dan Event Handling

Menggunakan event handling untuk menjalankan fungsi tombol:

Tambah Rental

Hapus Pilihan

Export CSV

Tampilkan Semua

Pencarian data secara langsung

5. Form Input dan Validasi

Menerapkan validasi untuk:

Memastikan seluruh kolom wajib diisi.

Memastikan harga dan lama sewa berupa angka.

Memastikan harga dan durasi lebih dari nol.

Memastikan satuan sewa dipilih.

Mencegah penggunaan ID rental yang sama.

🏗️ Arsitektur MVC (Model-View-Controller)

Project menggunakan pola arsitektur MVC untuk memisahkan tanggung jawab setiap bagian aplikasi.

Model

Mengelola data, atribut, dan proses pengolahan data.

File:

Rental.java

Pelanggan.java

JasaRentalSepeda.java

RentalRepository.java

FileService.java

View

Mengatur tampilan antarmuka pengguna menggunakan JavaFX.

File:

RentalView.java

Controller

Menghubungkan Model dan View serta mengatur alur interaksi pengguna.

File:

RentalController.java

Main Application

File JasaRentalSepeda.java digunakan sebagai titik awal untuk menjalankan aplikasi JavaFX.
