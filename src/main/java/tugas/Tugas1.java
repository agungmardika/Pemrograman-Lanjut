package Tugas;

import java.util.Scanner;

public class Tugas1 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;
        int jamTidur = -1;

        do {

            pilihan = programMenu();

            switch (pilihan) {

                case 1:
                    jamTidur = inputNilai("Masukkan jam tidur (1-10): ");
                    System.out.println("Status Tidur Anda: " + kondisiTidur(jamTidur) + "\n");
                    break;

                case 2:
                    tampilRingkasan(jamTidur);
                    break;

                case 3:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
            }

        } while (pilihan != 3);
    }

    static int programMenu() {

        System.out.println("==== Sistem Deteksi Tingkat Stres Harian ====");
        System.out.println("1. Input Evaluasi Jam Tidur");
        System.out.println("2. Tampilkan Hasil Deteksi");
        System.out.println("3. Keluar Program");
        System.out.print("Masukkan Pilihan : ");

        int pilihan = input.nextInt();
        input.nextLine();

        return pilihan;
    }

    static void tampilRingkasan(int jamTidur) {

        if (jamTidur == -1) {
            System.out.println("Anda belum menginput jam tidur.\n");
            return;
        }

        System.out.println("=== RINGKASAN KONDISI ===");
        System.out.println("Tidur : " + kondisiTidur(jamTidur));

        if (kondisiTidur(jamTidur).equals("sangat kurang")) {
            System.out.println("Rekomendasi: Anda butuh istirahat dan relaksasi.\n");
        } else {
            System.out.println("Rekomendasi: Kondisi Anda cukup baik.\n");
        }
    }

    static String kondisiTidur(int jamTidur) {

        return (jamTidur >= 8 && jamTidur <= 10)
                ? "cukup"
                : (jamTidur >= 5)
                        ? "kurang"
                        : "sangat kurang";
    }

    static int inputNilai(String pesan) {
        int nilai;
        do {
            System.out.print(pesan);
            nilai = input.nextInt();
            input.nextLine();

            if (nilai < 1 || nilai > 10) {
                System.out.println("[ ERROR : Nilai harus 1 - 10 ]");
            }

        } while (nilai < 1 || nilai > 10);

        return nilai;
    }
}