package pembelajaran.sorting;

import java.util.Scanner;

public class bubbleSort {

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
    }

    static void printArray(int arr[], int size) {
        int i;
        for (i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] array = {-2, 45, 0, 11, -9};
        
        int size = array.length;
        BubbleSort(array, size);
        System.out.println("Sorted Array : ");
        printArray(array, size);
    }
}
