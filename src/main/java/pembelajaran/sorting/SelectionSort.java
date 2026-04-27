package pembelajaran.sorting;

public class SelectionSort {

    public static void SelectionSort(int array[], int size) {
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
    }

    public static void printArray(int array[], int size) {
        for (int j = 0; j < size; j++) {
            System.out.print(array[j] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] array = {20, 12, 10, 15, 2};
        int size = array.length;
        SelectionSort(array, size);

        System.out.println("Sorted Array (Ascending) : ");
        printArray(array, size);
    }
}
