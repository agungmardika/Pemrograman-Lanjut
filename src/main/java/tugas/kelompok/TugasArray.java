package tugas.kelompok;

import java.util.Scanner;

public class TugasArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kodeBarang = {"L001", "L002", "L003", "L004", "L005", "L006", "L007"};
        String[] namaBarang = {"ASUS VivoBook", "Lenovo IdeaPad", "Apple MacBook Air",
            "Acer Aspire 5", "Lenovo LOQ", "MSI Modern", "Samsung Galaxy Book"};
        int[] hargaBarang = {7500000, 8200000, 16000000, 7800000, 13000000, 13500000, 12000000};

        
        String[] beliKode = new String[10];
        String[] beliNama = new String[10];
        int[] beliHarga = new int[10];
        int[] beliJumlah = new int[10];
        int[] beliTotal = new int[10];

        int n = 0;
        int grandTotal = 0;
        String lagi = "Y";

        System.out.println("=== Program Daftar Pembelian Laptop ===");
        System.out.println("Katalog:");
        for (int i = 0; i < kodeBarang.length; i++) {
            System.out.println(kodeBarang[i] + " = " + namaBarang[i] + " (Rp." + hargaBarang[i] + ")");
        }
        System.out.println();

        while (lagi.equalsIgnoreCase("Y") && n < 10) {
            System.out.print("Masukkan kode barang (L001-L007): ");
            String kode = input.next();

            boolean ketemu = false;

            for (int i = 0; i < kodeBarang.length; i++) {
                if (kode.equalsIgnoreCase(kodeBarang[i])) {

                    beliKode[n] = kodeBarang[i];
                    beliNama[n] = namaBarang[i];
                    beliHarga[n] = hargaBarang[i];

                    do {
                        System.out.print("Jumlah Unit: ");
                        beliJumlah[n] = input.nextInt();
                        if (beliJumlah[n] < 0) {
                            System.out.println("Jumlah tidak boleh negatif, masukkan ulang!");
                        }
                    } while (beliJumlah[n] < 0);

                    beliTotal[n] = beliHarga[n] * beliJumlah[n];
                    grandTotal += beliTotal[n];

                    n++;
                    ketemu = true;
                    break;
                }
            }

            if (!ketemu) {
                System.out.println("Kode barang tidak ditemukan!");
            }

            if (n == 10) {
                System.out.println("Keranjang sudah penuh (maks 10 item)!");
                break;
            }

            do {
                System.out.print("Tambah barang lagi? (Y/N): ");
                lagi = input.next();
                if (!lagi.equalsIgnoreCase("Y") && !lagi.equalsIgnoreCase("N")) {
                    System.out.println("Input tidak valid! Masukkan Y atau N.");
                }
            } while (!lagi.equalsIgnoreCase("Y") && !lagi.equalsIgnoreCase("N"));
        }

        tampilPembelian(beliKode, beliNama, beliHarga, beliJumlah, beliTotal, n, grandTotal);
        input.close();
    }

    public static void tampilPembelian(String[] kode, String[] nama, int[] harga,
            int[] jumlah, int[] total, int n, int grandTotal) {

        System.out.println();
        System.out.println("========== DAFTAR PEMBELIAN ==========");
        System.out.println("Kode  | Nama Barang         | Harga       | Jumlah | Total");
        System.out.println("------+---------------------+-------------+--------+-------------");

        for (int i = 0; i < n; i++) {
            System.out.println(
                    kode[i] + " | "
                    + nama[i] + " | Rp."
                    + harga[i] + " | "
                    + jumlah[i] + " | Rp."
                    + total[i]
            );
        }

        System.out.println("------+---------------------+-------------+--------+-------------");
        System.out.println("Grand Total: Rp." + grandTotal);
        System.out.println("======================================");
    }
}
