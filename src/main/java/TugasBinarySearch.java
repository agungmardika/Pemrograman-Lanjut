
import java.util.Scanner;

public class TugasBinarySearch {

    public static int binarySearch(int[] data, int target) {
        int left = 0;
        int right = data.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (data[mid] == target) {
                return mid;
            } else if (data[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] data = new int[13];

        System.out.println("=== Input 13 Data (Harus Terurut) ===");
        for (int i = 0; i < data.length; i++) {
            System.out.print("Masukkan data index ke-" + i + ": ");
            data[i] = input.nextInt();
        }

        System.out.print("\nMasukkan angka yang ingin dicari: ");
        int cari = input.nextInt();

        int hasil = binarySearch(data, cari);

        if (hasil != -1) {
            System.out.println("Angka ditemukan di index ke-" + hasil);
        } else {
            System.out.println("Angka tidak ditemukan");
        }

    }
}
