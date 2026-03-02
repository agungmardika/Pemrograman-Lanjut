package latihan;

import java.util.Scanner;

public class Latihan1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nilai = 0;
        System.out.print("Jumlah Nilai : ");
        nilai = input.nextInt();

        for (int i = 0; i <= nilai; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println("");

        }
    }
}
