/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS2;

import java.util.Scanner;

/**
 *
 * @author Braviano Reihan Ali 265314032
 */
public class teskasir {
     public static void main(String[] args) {
        menu();
    }

    static Scanner input = new Scanner(System.in);
    static String[] namaTransaksi = new String[100];
    static int[] jumlahTransaksi = new int[100];

    static int banyakBarang = 0;
    static int totalBelanja = 0;
    static int diskon = 0;
    static int totalBayar = 0;
    static int uangPembayaran = 0;
    static int kembalian = 0;
    static double persentaseDiskon = 0;

    static String[] namaBarang = {
        "Indomie", "Aqua", "Roti", "Susu"
    };

    static int[] hargaBarang = {
        3500, 4000, 5000, 6500
    };

    static void menu() {
        int pilihan;

        do {
            System.out.println("1. Cek Harga");
            System.out.println("2. Input Barang");
            System.out.println("3. Cetak Struk");
            System.out.println("4. Selesai");
            System.out.print("Pilih Menu : ");

            while (!input.hasNextInt()) {
                System.out.print("Hanya bisa angka : ");
                input.next();
            }
            pilihan = input.nextInt();
            System.out.println("Processing choice " + pilihan);

            switch (pilihan) {
                case 1:
                    cekHarga();
                    System.out.println("================================");
                    System.out.println("Selesai Proses, Kembali...");
                    System.out.println();
                    System.out.println();
                    break;
                case 2:
                    System.out.println();
                    System.out.println();
                    System.out.println("================================");
                    inputBarang();
                    System.out.println("================================");
                    System.out.println();
                    break;
                case 3:
                    if (banyakBarang == 0) {
                        System.out.println("");
                        System.out.println("Pilih menu 2 terlebih dahulu !");
                        System.out.println("");
                        break;
                    }
                    cetakStruk();
                    System.out.println("==============================");
                    break;
                case 4:

                    for (int i = 0; i < 50; i++) {
                        System.out.println();
                    }
                    System.out.println("==============================");
                    System.out.println("                              ");
                    System.out.println("       PROGRAM SELESAI       ");
                    System.out.println("          \\(^_^)/             ");
                    System.out.println("                              ");
                    System.out.println("==============================");
                    break;
                default:
                    System.out.println("Pilihan tidak ada");
            }
        } while (pilihan != 4);
    }

    static void cekHarga() {
        System.out.println("===== CEK HARGA BARANG =====");
        String nama = input.nextLine();
        System.out.print("Masukkan nama barang: ");
        nama = input.nextLine().trim();
        int indeks = cariBarang(nama);
        if (indeks != -1) {
            System.out.println("----------------------------");
            System.out.println("Nama  : " + namaBarang[indeks]);
            System.out.println("Harga : Rp" + hargaBarang[indeks]);
            System.out.println("----------------------------");
        } else {
            System.out.println("Barang tidak ditemukan!");
        }
    }

    static void inputBarang() {
        System.out.print("Jumlah jenis barang: ");
        int jumlah = input.nextInt();
        input.nextLine();
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama barang: ");
            String nama = input.nextLine();
            int indeks = cariBarang(nama);
            if (indeks != -1) {
                namaTransaksi[banyakBarang] = namaBarang[indeks];
                System.out.print("Jumlah beli: ");
                jumlahTransaksi[banyakBarang] = input.nextInt();
                input.nextLine();
                banyakBarang++;
            } else {
                System.out.println("Barang tidak ditemukan!");
                i--;
            }
        }
    }

    static void cekDiskon() {
        System.out.println("Apakah Anda Memiliki Member? (Y/N): ");
        String status = input.next();
        persentaseDiskon = 0;

        if (status.equalsIgnoreCase("Y")) {
            persentaseDiskon += 0.05;
        }
        if (totalBelanja >= 100000) {
            persentaseDiskon += 0.10;
        }
        diskon = (int) (totalBelanja * persentaseDiskon);
        totalBayar = totalBelanja - diskon;

    }

    static void cetakStruk() {
        hitungTotal();
        cekDiskon();
        metodePembayaran();
        System.out.println("\n==================================================================");
        System.out.println("                   STRUK BELANJA");
        System.out.println("====================================================================");
        System.out.println("");
        System.out.println("--------------------------------------------------------------------");
        System.out.println("Nama Barang\tJumlah Barang\t\tHarga\t\tTotal");
        System.out.println("--------------------------------------------------------------------");

        for (int i = 0; i < banyakBarang; i++) {
            int indeks = cariBarang(namaTransaksi[i]);
            int subtotal = hargaBarang[indeks] * jumlahTransaksi[i];

            System.out.println(namaTransaksi[i] + "\t\t" + jumlahTransaksi[i] + "\t\t\t"
                    + hargaBarang[indeks] + "\t\t" + subtotal);
        }
        System.out.println("--------------------------------------------------------------------");
        System.out.println("Total Belanja    : Rp" + totalBelanja);
        System.out.println("Diskon           : Rp" + diskon);
        System.out.println("Total Bayar      : Rp" + totalBayar);
        System.out.print("Kembalian : ");
        System.out.println(kembalian);
    }

    static int cariBarang(String nama) {
        for (int i = 0; i < namaBarang.length; i++) {
            if (namaBarang[i].equalsIgnoreCase(nama)) {
                return i;
            }
        }
        return -1;
    }

    static void hitungTotal() {
        totalBelanja = 0;
        for (int i = 0; i < banyakBarang; i++) {
            int indeks = cariBarang(namaTransaksi[i]);
            int subtotal = hargaBarang[indeks] * jumlahTransaksi[i];
            totalBelanja += subtotal;
        }
        System.out.println("Total Belanja: Rp" + totalBelanja);
        System.out.println("");

    }

    static void metodePembayaran() {
        int metode;
        System.out.println("================================");
        do {
            System.out.println("Pilih metode pembayaran (1-3)");
            System.out.println("1. Qris");
            System.out.println("2. Debit");
            System.out.println("3. Cash");
            System.out.print("Metode pembayaran : ");
            metode = input.nextInt();
            if (metode <= 0 || metode > 3) {
                System.out.println("");
                System.out.println("Metode tidak ada! Silahkan pilih ulang ");
                System.out.println("");
            }
        } while (metode <= 0 || metode > 3);

        if (metode == 3) {
            System.out.print("Uang yang diberi : ");
            uangPembayaran = input.nextInt();
            if (uangPembayaran > totalBelanja) {
                kembalian = uangPembayaran - totalBelanja;

            }
        }
        System.out.println("================================");
    }
    }

    

