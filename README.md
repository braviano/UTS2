# 🛒 Program Kasir Sederhana

![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk)
![IDE](https://img.shields.io/badge/IDE-NetBeans-blue?style=for-the-badge&logo=apachenetbeanside)
![Platform](https://img.shields.io/badge/Platform-Console-lightgrey?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Development-yellow?style=for-the-badge)

Program kasir sederhana berbasis **Java Console** yang dibuat untuk memenuhi tugas Ujian Tengah Semester (UTS) mata kuliah pemrograman.

Program ini dirancang untuk melakukan simulasi transaksi penjualan, mulai dari pengecekan harga barang, input pembelian, perhitungan total belanja, hingga pencetakan struk transaksi.

---

## 📌 Fitur Utama

- **Cek Harga Barang** — Mencari barang berdasarkan nama dan menampilkan harganya.
- **Input Barang** — Memasukkan barang yang dibeli beserta jumlahnya.
- **Hitung Total Belanja** — Menghitung total harga seluruh barang yang dibeli.
- **Sistem Diskon** — Menghitung diskon berdasarkan status keanggotaan dan nominal belanja.
- **Cetak Struk** — Menampilkan rincian barang, jumlah pembelian, harga, subtotal, dan total transaksi.

## 🛍️ Katalog Barang

Berikut merupakan daftar barang yang tersedia dalam program:

| No. | Nama Barang | Harga |
|:---:|---|---:|
| 1 | Indomie | Rp3.500 |
| 2 | Aqua | Rp4.000 |
| 3 | Roti | Rp5.000 |
| 4 | Susu | Rp6.500 |

## 💸 Ketentuan Diskon

Program memiliki fungsi perhitungan diskon berdasarkan dua kondisi:

| Kondisi | Diskon |
|---|---:|
| Member | 5% |
| Total belanja ≥ Rp100.000 | 10% |
| Member + Total belanja ≥ Rp100.000 | 15% |

Diskon bersifat akumulatif apabila kedua kondisi terpenuhi.

## 🖥️ Menu Program

Program menyediakan enam pilihan menu utama:

```text
================================
          PROGRAM KASIR
================================
1. Cek Harga
2. Input Barang
3. Hitung Total
4. Cek Diskon
5. Cetak Struk
6. Selesai
================================
Pilih Menu:
```

## ⚙️ Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Java | Bahasa pemrograman utama |
| Java Scanner | Mengambil input pengguna |
| Array | Menyimpan katalog dan transaksi |
| Method | Memisahkan fungsi program |
| Switch-Case | Mengatur pilihan menu |
| Looping | Mengulang proses transaksi |
| Linear Search | Mencari barang berdasarkan nama |

## 🚀 Cara Menjalankan

### Persyaratan

- Java Development Kit (JDK)
- Apache NetBeans atau Visual Studio Code
- Terminal / Command Prompt

### 1. Clone Repository

```bash
git clone https://github.com/USERNAME/NAMA-REPOSITORY.git
```

### 2. Masuk ke Folder Project

```bash
cd NAMA-REPOSITORY
```

### 3. Compile Program

Jika menggunakan struktur project NetBeans dengan folder `src`:

```bash
javac -d . src/UTS2/teskasir.java
```

### 4. Jalankan Program

```bash
java UTS2.teskasir
```

## 📂 Struktur Program

```text
Project/
│
├── src/
│   └── UTS2/
│       └── teskasir.java
│
└── README.md
```

## 📚 Konsep Pemrograman

Project ini menerapkan beberapa konsep dasar pemrograman Java yang telah dipelajari, antara lain:

- Deklarasi variabel dan tipe data.
- Penggunaan array satu dimensi.
- Penggunaan method dan parameter.
- Percabangan menggunakan `if-else`.
- Percabangan menggunakan `switch-case`.
- Perulangan menggunakan `for` dan `do-while`.
- Penggunaan `Scanner` untuk input.
- Pencarian data menggunakan Linear Search.

## 👨‍💻 Pengembang

**Braviano Reihan Ali**

- NIM: 265314032
- Project: Program Kasir Sederhana
- Bahasa: Java

---

<p align="center">
  Made with Java ☕
</p>

<p align="center">
  <i>Academic Project — Ujian Tengah Semester</i>
</p>