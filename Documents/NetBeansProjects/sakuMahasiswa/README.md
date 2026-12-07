
# SakuMahasiswa

## Deskripsi Aplikasi

SakuMahasiswa merupakan aplikasi desktop berbasis Java yang digunakan untuk membantu mahasiswa dalam mencatat dan mengelola pemasukan serta pengeluaran keuangan pribadi.

Aplikasi ini dibuat untuk memudahkan mahasiswa mengetahui jumlah saldo, melihat riwayat transaksi, dan memantau kondisi keuangan secara lebih teratur.

## Fitur Aplikasi

1. Menambahkan transaksi pemasukan.
2. Menambahkan transaksi pengeluaran.
3. Memilih kategori transaksi.
4. Memilih tanggal transaksi.
5. Melihat saldo saat ini.
6. Melihat total pemasukan dan pengeluaran.
7. Melihat riwayat transaksi.
8. Melihat rekap keuangan bulanan.
9. Memperkirakan ketahanan saldo.
10. Menyimpan data transaksi menggunakan file handling.
11. Memuat kembali data transaksi ketika aplikasi dijalankan.

## Teknologi yang Digunakan

- Java
- JavaFX
- Maven
- JUnit 5
- NetBeans IDE

## Arsitektur Aplikasi

Aplikasi menggunakan arsitektur Model-View-Controller (MVC) dengan tambahan service untuk pengelolaan penyimpanan data.

### 1. Model

Package `model` digunakan untuk merepresentasikan data transaksi.

- `Transaksi.java`: kelas dasar transaksi.
- `Pemasukan.java`: kelas transaksi pemasukan.
- `Pengeluaran.java`: kelas transaksi pengeluaran.

### 2. View

Package `view` digunakan untuk menampilkan antarmuka aplikasi.

- `MainView.java`: menampilkan dashboard, form transaksi, riwayat, dan rekap bulanan.

### 3. Controller

Package `controller` digunakan untuk mengatur proses aplikasi dan menghubungkan View dengan Model.

- `KeuanganController.java`: mengelola transaksi, validasi, perhitungan saldo, dan rekap keuangan.

### 4. Service

Package `service` digunakan untuk menangani penyimpanan dan pembacaan data.

- `FileHandler.java`: menyimpan dan membaca data transaksi dari file.

## Struktur Project

```text
sakuMahasiswa
├── pom.xml
├── README.md
└── src
    ├── main
    │   ├── java
    │   │   └── com.mycompany.sakumahasiswa
    │   │       ├── App.java
    │   │       ├── model
    │   │       │   ├── Transaksi.java
    │   │       │   ├── Pemasukan.java
    │   │       │   └── Pengeluaran.java
    │   │       ├── view
    │   │       │   └── MainView.java
    │   │       ├── controller
    │   │       │   └── KeuanganController.java
    │   │       └── service
    │   │           └── FileHandler.java
    │   └── resources
    └── test
        └── java
            └── com.mycompany.sakumahasiswa
                └── controller
                    └── KeuanganControllerTest.java
```

## Cara Menjalankan Aplikasi

1. Pastikan Java Development Kit sudah terpasang.
2. Buka project SakuMahasiswa menggunakan NetBeans IDE.
3. Pastikan dependency Maven berhasil dimuat.
4. Jalankan project melalui NetBeans.
5. Aplikasi akan menampilkan halaman utama SakuMahasiswa.

## Cara Menjalankan Unit Test

1. Buka project SakuMahasiswa di NetBeans.
2. Pastikan dependency JUnit 5 sudah tersedia.
3. Klik kanan project.
4. Pilih menu Test.
5. Periksa hasil pengujian pada jendela Test Results.

## Penyimpanan Data

Data transaksi disimpan menggunakan file teks bernama `transaksi.txt`.

Aplikasi membaca data dari file tersebut ketika dijalankan sehingga transaksi yang sebelumnya disimpan tetap dapat ditampilkan kembali.

## Pengujian

Pengujian aplikasi dilakukan menggunakan JUnit 5 pada bagian Controller untuk memastikan proses transaksi, perhitungan saldo, validasi input, dan penanganan kondisi kesalahan berjalan sesuai harapan.

## Pengembang

Project ini dibuat sebagai tugas Ujian Akhir Semester mata kuliah Pemrograman Berorientasi Objek (PBO).

Program Studi Sistem Informasi  
Jurusan Ilmu Komputer  
Fakultas Matematika dan Ilmu Pengetahuan Alam  
Universitas Lampung
```
