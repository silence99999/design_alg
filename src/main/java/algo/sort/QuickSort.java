package algo.sort;

import java.util.Random;

public class QuickSort {
    private final Random rand = new Random();

    private int currentDepth;
    private int maxDepth;

    public void sort(int[] arr) {
        currentDepth = 0;
        maxDepth = 0;
        quicksort(arr, 0, arr.length - 1, 1);
    }

    private void quicksort(int[] arr, int low, int high, int depth) {
        if (low < high) {

            currentDepth = depth;
            if (currentDepth > maxDepth) {
                maxDepth = currentDepth;
            }

            int p = partition(arr, low, high);
            quicksort(arr, low, p - 1, depth + 1);
            quicksort(arr, p + 1, high, depth + 1);
        }
    }

    private int partition(int[] arr, int low, int high) {

        int pivotIndex = low + rand.nextInt(high - low + 1);
        swap(arr, pivotIndex, high);

        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }


    public int getMaxDepth() {
        return maxDepth;
    }
}
