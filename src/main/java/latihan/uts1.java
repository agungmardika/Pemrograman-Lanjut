package latihan;

import java.util.ArrayList;
import java.util.Scanner;

public class uts1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<String> nama = new ArrayList<>();
        ArrayList<Integer> nilai = new ArrayList<>();

        String lanjut;

        do {
            System.out.print("Masukan nama mahasiswa: ");
            String n = input.nextLine();
            nama.add(n);

            System.out.print("Masukan nilai ujian " + n + ": ");
            int val = input.nextInt();
            nilai.add(val);
            input.nextLine(); // buang enter

            System.out.print("Ketik \"y\" untuk memasukan nilai mahasiswa lain: ");
            lanjut = input.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        int total = 0;
        for (int i = 0; i < nilai.size(); i++) {
            total += nilai.get(i);
        }

        double rata = (double) total / nilai.size();

        System.out.println("\nNilai rerata ujian adalah: " + rata);

        System.out.println("Mahasiswa yang memiliki nilai di atas rerata adalah:");
        for (int i = 0; i < nilai.size(); i++) {
            if (nilai.get(i) > rata) {
                System.out.print(nama.get(i) + " ");
            }
        }
    }
}
