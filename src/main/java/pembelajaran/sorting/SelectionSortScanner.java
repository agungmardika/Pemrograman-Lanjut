package pembelajaran.sorting;

import java.util.Scanner;

public class SelectionSortScanner {


        public static void SelectionSortAscending(int array[], int size) {
            size = array.length;
            for (int step = 0; step < size - 1; step++) {
                int min_idx = step;
                for (int i = step + 1; i < size; i++) {
                    if (array[i] < array[min_idx]) {
                        min_idx = i;
                    }
                }
                int temp = array[step];
                array[step] = array[min_idx];
                array[min_idx] = temp;

            }
            for (int k = 0; k < size; k++) {
                System.out.print(array[k] + " ");
            }
            System.out.println();
        }

        public static void SelectionSortDescending(int array[], int size) {
            size = array.length;
            for (int step = 0; step < size - 1; step++) {
                int max_idx = step;
                for (int i = step + 1; i < size; i++) {
                    if (array[i] > array[max_idx]) {
                        max_idx = i;
                    }
                }
                int temp = array[step];
                array[step] = array[max_idx];
                array[max_idx] = temp;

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

            System.out.println("\nSorted Array (Ascending) : ");
            SelectionSortAscending(array, size);
            System.out.println("\nSorted Array (Descending) : ");
            SelectionSortDescending(array, size);

        }
}
