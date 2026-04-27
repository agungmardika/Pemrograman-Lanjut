package pembelajaran.sorting;

import java.util.Scanner;

public class BubbleSortScanner {

    public static void BubbleSort(int array[], int size) {

        boolean sorted = false;
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    sorted = true;
                }
            }
            if (sorted == false) {
                break;
            }
        }
        
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void BubbleSortDescending(int array[], int size) {

        boolean sorted = false;
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    sorted = true;
                }
            }
            if (sorted == false) {
                break;
            }

        }
        for (int k = 0; k < size; k++) {
            System.out.print(array[k] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input 10 Data Array : ");
        int size = 10;
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = input.nextInt();
        }
        System.out.println("\nSorted Ascending Array (Ascending) : ");
        BubbleSort(array, size);
        System.out.println("\nSorted Ascending Array (Descending) : ");
        BubbleSortDescending(array, size);
    }
}
