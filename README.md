# Program Kasir Sederhana (Java)

Program kasir sederhana berbasis **Java Console** yang dibuat untuk memenuhi tugas UTS mata kuliah pemrograman. Program ini memungkinkan pengguna melakukan transaksi pembelian barang, mengecek harga, menghitung total belanja, dan mendapatkan diskon.

## Fitur

- **Cek Harga Barang** — Menampilkan harga barang berdasarkan nama.
- **Input Barang** — Memasukkan barang dan jumlah pembelian.
- **Hitung Total** — Menghitung keseluruhan harga belanja.
- **Sistem Diskon** — Memberikan diskon berdasarkan status member dan total pembelian.
- **Cetak Struk** — Menampilkan rincian transaksi, subtotal, diskon, dan total pembayaran.

## Katalog Barang

| Nama Barang | Harga |
|---|---:|
| Indomie | Rp3.500 |
| Aqua | Rp4.000 |
| Roti | Rp5.000 |
| Susu | Rp6.500 |

## Ketentuan Diskon

| Kondisi | Diskon |
|---|---:|
| Member | 5% |
| Total belanja ≥ Rp100.000 | 10% |
| Member dan belanja ≥ Rp100.000 | 15% |

Diskon bersifat akumulatif berdasarkan kondisi yang terpenuhi.

## Teknologi

- Java
- Java Scanner (`java.util.Scanner`)
- Array
- Method
- Switch-Case
- Looping (`do-while`, `for`)
- Searching (Linear Search)

## Cara Menjalankan

1. Pastikan Java JDK sudah terinstal.
2. Clone repository:

   ```bash
   git clone https://github.com/USERNAME/NAMA-REPOSITORY.git
   ```

3. Masuk ke folder project.
4. Compile program:

   ```bash
   javac -d . teskasir.java
   ```

5. Jalankan program:

   ```bash
   java UTS2.teskasir
   ```

## Menu Program

```text
1. Cek Harga
2. Input Barang
3. Hitung Total
4. Cek Diskon
5. Cetak Struk
6. Selesai
```

## Pengembang

**Braviano Reihan Ali**

NIM: 265314032

---

*Project ini dibuat sebagai bagian dari tugas Ujian Tengah Semester (UTS) pemrograman Java.*