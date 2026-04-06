package pembelajaran;

import java.util.Scanner;
import java.util.ArrayList;

public class BelajarArrayList {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> daftarBuah = new ArrayList<>();

        String pilihan;

        do {
            System.out.print("Masukkan nama buah: ");
            String buah = input.nextLine();
            daftarBuah.add(buah);

            while (true) {
                System.out.print("Apakah anda ingin menambah data? (Y/N): ");
                pilihan = input.nextLine();

                if (pilihan.equalsIgnoreCase("Y") || pilihan.equalsIgnoreCase("N")) {
                    break;
                } else {
                    System.out.println("Input tidak valid! Harap masukkan Y atau N.");
                }
            }

        } while (pilihan.equalsIgnoreCase("Y"));

        System.out.println("\nDaftar Nama Buah:");
        for (int i = 0; i < daftarBuah.size(); i++) {
            System.out.println((i + 1) + ". " + daftarBuah.get(i));
        }

    }
}
